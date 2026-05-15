package part3.part3_1;

public class ElectricCar extends Car implements Electric {
    private double batteryLevel;
    private final double maxRangeKm;

    public ElectricCar(String brand, String model, int year, double fuelLevel,
                       int doors, boolean automatic,
                       double batteryLevel, double maxRangeKm) {
        super(brand, model, year, fuelLevel, doors, automatic);
        if (batteryLevel < 0.0 || batteryLevel > 1.0) {
            throw new IllegalArgumentException("batteryLevel должен быть в [0.0; 1.0]");
        }
        this.batteryLevel = batteryLevel;
        this.maxRangeKm = maxRangeKm;
    }

    @Override
    public double getFuelConsumption() {
        return 0;
    }

    @Override
    public String getType() {
        return "Электромобиль";
    }

    @Override
    public double getBatteryLevel() {
        return batteryLevel;
    }

    @Override
    public double getRangeKm() {
        return maxRangeKm * batteryLevel;
    }

    @Override
    public void charge(double hours) {
        batteryLevel = Math.min(1.0, batteryLevel + 0.20 * hours);
    }

    @Override
    public String toString() {
        return String.format("%s %s %s (%d), батарея: %.0f%%, запас хода: %.0f км",
                getType(), getBrand(), getModel(), getYear(), batteryLevel * 100, getRangeKm());
    }
}
