package carCompanny;
 //done

public class Vehicle {
	String brand;
    int maxSpeed;

    Vehicle(String brand, int maxSpeed) {
        this.brand = brand;
        this.maxSpeed = maxSpeed;
    }

    void maxSpeed() {
        System.out.println("Maximum Speed: " + maxSpeed + " km/h");
    }
  	
}

class Car extends Vehicle {
    int seats;

    Car(String brand, int maxSpeed, int seats) {
        super(brand, maxSpeed);
        this.seats = seats;
    }
}

class Bicycle extends Vehicle {
    boolean hasGear;

    Bicycle(String brand, int maxSpeed, boolean hasGear) {
        super(brand, maxSpeed);
        this.hasGear = hasGear;
    }
}

class Scooter extends Vehicle {
    boolean electric;

    Scooter(String brand, int maxSpeed, boolean electric) {
        super(brand, maxSpeed);
        this.electric = electric;
    }
}
 