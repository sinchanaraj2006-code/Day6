class Vehicle {
    String brand;
    int speed;

    // Constructor
    Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }
}

class CarInherit extends Vehicle {
    String fuelType;

    // Constructor
    CarInherit(String brand, int speed, String fuelType) {
        super(brand, speed);
        this.fuelType = fuelType;
    }

    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed + " km/h");
        System.out.println("Fuel Type: " + fuelType);
    }

    public static void main(String[] args) {
        CarInherit car = new CarInherit("Toyota", 120, "Petrol");
        car.displayDetails();
    }
}