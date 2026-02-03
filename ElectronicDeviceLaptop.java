class ElectronicDevice {
    String brand;

    // Constructor
    ElectronicDevice(String brand) {
        this.brand = brand;
    }

    void powerOn() {
        System.out.println(brand + " device is powering on");
    }
}

class Laptop extends ElectronicDevice {
    int ramSize;

    // Constructor
    Laptop(String brand, int ramSize) {
        super(brand);
        this.ramSize = ramSize;
    }

    void displaySpecs() {
        System.out.println("RAM: " + ramSize + "GB");
    }

    public static void main(String[] args) {
        Laptop laptop = new Laptop("Dell", 16);
        laptop.powerOn(); // parent method
        laptop.displaySpecs(); // child method
    }
}