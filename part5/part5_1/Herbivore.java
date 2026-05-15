package part5.part5_1;

public abstract class Herbivore extends Animal {

    public Herbivore(String name, int age, double weight, int energyLevel) {
        super(name, age, weight, energyLevel);
    }

    public void graze() {
        energyLevel = clamp(energyLevel + 15);
        System.out.printf("%s пасётся (энергия %d)%n", name, energyLevel);
    }
}
