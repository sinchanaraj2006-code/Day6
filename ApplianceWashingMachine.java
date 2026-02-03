class Appliance {
    int powerRating;

    // Constructor
    Appliance(int powerRating) {
        this.powerRating = powerRating;
    }

    void turnOn() {
        System.out.println("Appliance with " + powerRating + "W is turned on");
    }
}

class WashingMachine extends Appliance {
    // Constructor
    WashingMachine(int powerRating) {
        super(powerRating);
    }

    void washClothes() {
        System.out.println("Washing machine is washing clothes");
    }

    public static void main(String[] args) {
        WashingMachine wm = new WashingMachine(1500);
        wm.turnOn();
        wm.washClothes();
    }
}