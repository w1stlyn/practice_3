package part5.part5_1;

public abstract class Predator extends Animal {

    public Predator(String name, int age, double weight, int energyLevel) {
        super(name, age, weight, energyLevel);
    }

    public void hunt() {
        energyLevel = clamp(energyLevel + 30);
        weight -= 0.5;
        System.out.printf("%s охотится (энергия %d, вес %.1f)%n", name, energyLevel, weight);
    }
}
