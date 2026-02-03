class MobileEncap {
    private int batteryLevel;

    // Constructor
    MobileEncap(int batteryLevel) {
        this.batteryLevel = Math.max(0, Math.min(100, batteryLevel));
    }

    void charge(int amount) {
        batteryLevel += amount;
        if (batteryLevel > 100) {
            batteryLevel = 100;
        }
        System.out.println("Charged. Battery: " + batteryLevel + "%");
    }

    void use(int amount) {
        batteryLevel -= amount;
        if (batteryLevel < 0) {
            batteryLevel = 0;
        }
        System.out.println("Used. Battery: " + batteryLevel + "%");
    }

    int getBatteryLevel() {
        return batteryLevel;
    }

    public static void main(String[] args) {
        MobileEncap mobile = new MobileEncap(50);
        mobile.charge(30);
        mobile.use(20);
        System.out.println("Battery: " + mobile.getBatteryLevel() + "%");
    }
}