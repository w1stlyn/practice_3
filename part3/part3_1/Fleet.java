package part3.part3_1;

import java.util.ArrayList;
import java.util.List;

public class Fleet {
    public static void main(String[] args) {
        List<Vehicle> vehicles = new ArrayList<>();
        vehicles.add(new Car("Toyota", "Camry", 2020, 0.8, 4, true));
        vehicles.add(new Car("Lada", "Vesta", 2022, 0.6, 4, false));
        vehicles.add(new Truck("Kamaz", "65117", 2018, 0.5, 12.0));
        vehicles.add(new ElectricCar("Tesla", "Model 3", 2023, 1.0, 4, true, 0.75, 500));

        double distance = 500;

        System.out.println("=== Автопарк ===");
        for (Vehicle v : vehicles) {
            System.out.println(v);
            System.out.printf("  Расход на %.0f км: %.2f л%n", distance, v.calculateFuelNeeded(distance));
            if (v instanceof Electric e) {
                System.out.printf("  Запас хода: %.0f км%n", e.getRangeKm());
            }
            System.out.println();
        }

        System.out.println("=== Полиморфизм ===");
        for (Vehicle v : vehicles) {
            if (v instanceof Car c) {
                c.honk();
            }
            if (v instanceof Electric e) {
                System.out.printf("  Электро — запас хода: %.0f км%n", e.getRangeKm());
            }
        }
    }
}
