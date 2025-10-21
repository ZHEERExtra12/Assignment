import garage.Car;
import garage.ElectricCar;
import garage.SportsCar;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Let's enter some car details.");

        System.out.println("\nEnter details for a regular car (brand model price):");
        String brand = input.next();
        String model = input.next();
        double price = input.nextDouble();
        Car car1 = new Car(brand, model, price);

        System.out.println("\nEnter details for an electric car (brand model price batteryCapacity):");
        brand = input.next();
        model = input.next();
        price = input.nextDouble();
        int battery = input.nextInt();
        ElectricCar eCar = new ElectricCar(brand, model, price, battery);

        System.out.println("\nEnter details for a sports car (brand model price topSpeed):");
        brand = input.next();
        model = input.next();
        price = input.nextDouble();
        double topSpeed = input.nextDouble();
        SportsCar sCar = new SportsCar(brand, model, price, topSpeed);

        System.out.println("\n=== Car Info ===");
        car1.showInfo();

        System.out.println("\n=== Electric Car Info ===");
        eCar.showInfo();

        System.out.println("\n=== Sports Car Info ===");
        sCar.showInfo();

        System.out.println("\n=== Price Comparisons ===");
        car1.comparePriceWith(eCar);
        eCar.comparePriceWith(sCar);
        car1.comparePriceWith(sCar);

        input.close();
    }
}
