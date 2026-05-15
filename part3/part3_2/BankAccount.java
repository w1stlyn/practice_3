package part3.part3_2;

public class BankAccount {
    private final String accountNumber;
    private double balance;
    private final String owner;
    private int failedAttempts;
    private boolean blocked;
    private String pin;

    private static final int MAX_FAILED_ATTEMPTS = 3;
    private static final double MASK_THRESHOLD = 100_000;

    public BankAccount(String accountNumber, String owner, String pin, double initialBalance) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.pin = pin;
        this.balance = initialBalance;
        this.failedAttempts = 0;
        this.blocked = false;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getOwner() { return owner; }
    public double getBalance() { return balance; }
    public boolean isBlocked() { return blocked; }
    public int getFailedAttempts() { return failedAttempts; }

    private boolean validatePin(String enteredPin) {
        return this.pin.equals(enteredPin);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Ошибка: сумма пополнения должна быть положительной");
            return;
        }
        balance += amount;
        System.out.printf("Пополнено: %.2f. Новый баланс: %s%n", amount, getMaskedBalance());
    }

    public void withdraw(String enteredPin, double amount) {
        if (blocked) {
            System.out.println("Отказ: счёт заблокирован");
            return;
        }
        if (!validatePin(enteredPin)) {
            failedAttempts++;
            System.out.println("Неверный PIN. Попытка " + failedAttempts + " из " + MAX_FAILED_ATTEMPTS);
            if (failedAttempts >= MAX_FAILED_ATTEMPTS) {
                blocked = true;
                System.out.println("Счёт ЗАБЛОКИРОВАН после " + MAX_FAILED_ATTEMPTS + " неудачных попыток");
            }
            return;
        }
        failedAttempts = 0;
        if (amount <= 0) {
            System.out.println("Ошибка: сумма должна быть положительной");
            return;
        }
        if (amount > balance) {
            System.out.println("Ошибка: недостаточно средств");
            return;
        }
        balance -= amount;
        System.out.printf("Снято: %.2f. Новый баланс: %s%n", amount, getMaskedBalance());
    }

    public String getMaskedBalance() {
        if (balance > MASK_THRESHOLD) {
            return "***** (скрыто)";
        }
        return String.format("%.2f", balance);
    }

    @Override
    public String toString() {
        String mark = blocked ? " [ЗАБЛОКИРОВАН]" : "";
        return String.format("Счёт %s (%s): %s%s",
                accountNumber, owner, getMaskedBalance(), mark);
    }

    public static void main(String[] args) {
        BankAccount acc = new BankAccount("ACC-001", "Иван Иванов", "1234", 5000);

        System.out.println(acc);
        acc.deposit(2000);
        acc.deposit(-500);

        acc.withdraw("0000", 1000);
        acc.withdraw("1111", 1000);
        System.out.println(acc);
        acc.withdraw("1234", 500);
        System.out.println(acc);

        acc.withdraw("9999", 100);
        acc.withdraw("9999", 100);
        acc.withdraw("9999", 100);
        System.out.println(acc);
        acc.withdraw("1234", 100);

        System.out.println("\n=== Маскировка крупных сумм ===");
        BankAccount rich = new BankAccount("ACC-002", "VIP", "9999", 250_000);
        System.out.println(rich);
    }
}
