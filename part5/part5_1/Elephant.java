package part5.part5_1;

public class Elephant extends Herbivore {

    public Elephant(String name, int age, double weight, int energyLevel) {
        super(name, age, weight, energyLevel);
    }

    @Override
    public void makeSound() {
        System.out.println(name + ": Тууут!");
    }

    public void trumpet() {
        energyLevel = clamp(energyLevel - 10);
        System.out.println(name + " трубит во весь хобот!");
    }
}
