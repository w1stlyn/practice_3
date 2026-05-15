package part5.part5_1;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Zoo {
    private final List<Animal> animals = new ArrayList<>();

    public void addAnimal(Animal a) {
        animals.add(a);
        System.out.println("В зоопарк добавлен: " + a.getName());
    }

    public void feedAll() {
        System.out.println("=== Кормим всех ===");
        for (Animal a : animals) {
            a.eat(500);
        }
    }

    public void makeNoise() {
        System.out.println("=== Звуки зоопарка ===");
        for (Animal a : animals) {
            a.makeSound();
        }
    }

    public List<Animal> getHungryAnimals() {
        List<Animal> hungry = new ArrayList<>();
        for (Animal a : animals) {
            if (a.getEnergyLevel() < 30) {
                hungry.add(a);
            }
        }
        return hungry;
    }

    public Optional<Animal> findAnimal(String name) {
        for (Animal a : animals) {
            if (a.getName().equalsIgnoreCase(name)) {
                return Optional.of(a);
            }
        }
        return Optional.empty();
    }

    public List<Animal> getAnimals() {
        return List.copyOf(animals);
    }

    public static void main(String[] args) {
        Zoo zoo = new Zoo();

        Lion simba = new Lion("Симба", 5, 190, 50);
        Lion nala = new Lion("Нала", 4, 160, 20);
        Elephant dumbo = new Elephant("Дамбо", 10, 4500, 25);

        zoo.addAnimal(simba);
        zoo.addAnimal(nala);
        zoo.addAnimal(dumbo);

        System.out.println();
        zoo.makeNoise();

        System.out.println();
        zoo.feedAll();

        System.out.println("\n=== Голодные животные (энергия < 30) ===");
        for (Animal a : zoo.getHungryAnimals()) {
            System.out.println("  " + a);
        }

        System.out.println("\n=== Поиск животного ===");
        zoo.findAnimal("Симба").ifPresentOrElse(
                a -> System.out.println("Найдено: " + a),
                () -> System.out.println("Не найдено")
        );
        zoo.findAnimal("Шерхан").ifPresentOrElse(
                a -> System.out.println("Найдено: " + a),
                () -> System.out.println("Шерхана нет в зоопарке")
        );

        System.out.println("\n=== Тренировка льва ===");
        simba.train("Сидеть");
        simba.train("Лапу");
        simba.train("Сидеть");
        System.out.println("Команды Симбы: " + simba.listCommands());

        System.out.println("\n=== Специальные действия ===");
        simba.roar();
        simba.hunt();
        dumbo.trumpet();
        dumbo.graze();

        System.out.println("\n=== Состояние зоопарка ===");
        for (Animal a : zoo.getAnimals()) {
            System.out.println("  " + a);
        }
    }
}
