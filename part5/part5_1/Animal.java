package part5.part5_1;

public abstract class Animal {
    protected String name;
    protected int age;
    protected double weight;
    protected int energyLevel;

    public Animal(String name, int age, double weight, int energyLevel) {
        this.name = name;
        this.age = age;
        this.weight = weight;
        this.energyLevel = clamp(energyLevel);
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public double getWeight() { return weight; }
    public int getEnergyLevel() { return energyLevel; }

    public void eat(int calories) {
        int gained = calories / 50;
        energyLevel = clamp(energyLevel + gained);
        weight += calories / 1000.0;
        System.out.printf("%s поел(а) (+%d калорий, энергия %d)%n", name, calories, energyLevel);
    }

    public void sleep(int hours) {
        energyLevel = clamp(energyLevel + hours * 5);
        System.out.printf("%s поспал(а) %d ч (энергия %d)%n", name, hours, energyLevel);
    }

    public abstract void makeSound();

    protected static int clamp(int value) {
        if (value < 0) return 0;
        if (value > 100) return 100;
        return value;
    }

    @Override
    public String toString() {
        return String.format("%s [%s, возраст=%d, вес=%.1f кг, энергия=%d]",
                name, getClass().getSimpleName(), age, weight, energyLevel);
    }
}
