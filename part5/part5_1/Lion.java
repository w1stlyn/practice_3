package part5.part5_1;

import java.util.ArrayList;
import java.util.List;

public class Lion extends Predator implements Trainable {
    private final List<String> commands = new ArrayList<>();

    public Lion(String name, int age, double weight, int energyLevel) {
        super(name, age, weight, energyLevel);
    }

    @Override
    public void makeSound() {
        System.out.println(name + ": Р-р-р!");
    }

    public void roar() {
        energyLevel = clamp(energyLevel - 5);
        System.out.println(name + " рычит мощно: РРРРРР!");
    }

    @Override
    public void train(String command) {
        if (!commands.contains(command)) {
            commands.add(command);
            System.out.printf("%s выучил команду \"%s\"%n", name, command);
        } else {
            System.out.printf("%s уже знает команду \"%s\"%n", name, command);
        }
    }

    @Override
    public List<String> listCommands() {
        return List.copyOf(commands);
    }
}
