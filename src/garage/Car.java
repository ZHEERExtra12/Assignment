package garage;

public class Car {
    private String brand;
    private String model;
    private double price;

    public Car(String brand, String model, double price) {
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    public void showInfo() {
        System.out.println("Car Info:");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: $" + price);
    }

    public void comparePriceWith(Car other) {
        if (this.price > other.price) {
            System.out.println(brand + " " + model + " costs more than " + other.brand + " " + other.model);
        } else if (this.price < other.price) {
            System.out.println(brand + " " + model + " costs less than " + other.brand + " " + other.model);
        } else {
            System.out.println(brand + " " + model + " costs the same as " + other.brand + " " + other.model);
        }
    }
}
