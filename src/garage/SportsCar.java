package garage;

public class SportsCar extends Car {
    private double topSpeed;

    public SportsCar(String brand, String model, double price, double topSpeed) {
        super(brand, model, price);
        this.topSpeed = topSpeed;
    }

    public void showInfo() {
        super.showInfo();
        System.out.println("Top Speed: " + topSpeed + " km/h");
    }
}
