package garage;

public class ElectricCar extends Car {
    private int batteryCapacity;

    public ElectricCar(String brand, String model, double price, int batteryCapacity) {
        super(brand, model, price);
        this.batteryCapacity = batteryCapacity;
    }

    public void showInfo() {
        super.showInfo();
        System.out.println("Battery: " + batteryCapacity + " kWh");
    }
}
