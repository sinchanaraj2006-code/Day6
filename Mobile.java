class Mobile {
    String brand;
    int batteryPercentage;

    // Constructor
    Mobile(String brand, int batteryPercentage) {
        this.brand = brand;
        this.batteryPercentage = Math.max(0, Math.min(100, batteryPercentage));
    }

    void charge(int percent) {
        batteryPercentage += percent;
        if (batteryPercentage > 100) {
            batteryPercentage = 100;
        }
        System.out.println("Charged by " + percent + "%. Battery: " + batteryPercentage + "%");
    }

    void useBattery(int percent) {
        batteryPercentage -= percent;
        if (batteryPercentage < 0) {
            batteryPercentage = 0;
        }
        System.out.println("Used " + percent + "%. Battery: " + batteryPercentage + "%");
    }

    public static void main(String[] args) {
        Mobile mobile = new Mobile("Samsung", 50);
        mobile.charge(30);
        mobile.useBattery(20);
        mobile.useBattery(80); // should go to 0
    }
}