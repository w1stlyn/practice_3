package part2.part2_2;

public class Fibonacci {

    public static long fibIterative(int n) {
        if (n < 0) throw new IllegalArgumentException("n должно быть >= 0");
        if (n < 2) return n;

        long a = 0, b = 1;
        int i = 2;
        while (i <= n) {
            long next = a + b;
            a = b;
            b = next;
            i++;
        }
        return b;
    }

    public static long fibFor(int n) {
        if (n < 0) throw new IllegalArgumentException("n должно быть >= 0");
        if (n < 2) return n;

        long a = 0, b = 1;
        for (int i = 2; i <= n; i++) {
            long next = a + b;
            a = b;
            b = next;
        }
        return b;
    }

    public static void main(String[] args) {
        System.out.println("=== F(0)..F(15) через while ===");
        for (int i = 0; i <= 15; i++) {
            System.out.println("F(" + i + ") = " + fibIterative(i));
        }

        System.out.println("\n=== F(0)..F(15) через for ===");
        for (int i = 0; i <= 15; i++) {
            System.out.println("F(" + i + ") = " + fibFor(i));
        }

        System.out.println("\n=== Первое число Фибоначчи > 1000 ===");
        int idx = 0;
        long value;
        do {
            value = fibFor(idx);
            idx++;
        } while (value <= 1000);
        System.out.println("F(" + (idx - 1) + ") = " + value);
    }
}
