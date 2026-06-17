//Name: Kritisha Thapa Class: BIT P (116245)
//Question no:11
import java.util.ArrayList;

abstract class Vehicle {
    protected String name;
    protected int rentalDays;

    public Vehicle(String name, int rentalDays) {
        this.name = name;
        this.rentalDays = rentalDays;
    }

    public abstract double calculateFee();

    public void printFee() {
        System.out.printf("%s fee for %d days: Rs. %.2f%n", name, rentalDays, calculateFee());
    }
}

class Bike extends Vehicle {
    public Bike(String name, int rentalDays) {
        super(name, rentalDays);
    }

    @Override
    public double calculateFee() {
        return rentalDays * 500;
    }
}

class Bus extends Vehicle {
    public Bus(String name, int rentalDays) {
        super(name, rentalDays);
    }

    @Override
    public double calculateFee() {
        return rentalDays * 3000;
    }
}

public class VechicleFleet {
    public static void main(String[] args) {
        ArrayList<Vehicle> fleet = new ArrayList<>();
        fleet.add(new Bike("Duke Bike", 2));
        fleet.add(new Bus("Deluxe Bus", 3));
        fleet.add(new Bike("Scooter", 4));

        for (Vehicle vehicle : fleet) {
            vehicle.printFee();
        }
    }
}
