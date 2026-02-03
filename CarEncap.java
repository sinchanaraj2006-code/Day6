class CarEncap {
    private int speed;

    // Constructor
    CarEncap(int speed) {
        setSpeed(speed);
    }

    void setSpeed(int speed) {
        if (speed >= 0 && speed <= 200) {
            this.speed = speed;
        } else {
            System.out.println("Speed must be between 0 and 200");
        }
    }

    int getSpeed() {
        return speed;
    }

    public static void main(String[] args) {
        CarEncap car = new CarEncap(100);
        System.out.println("Speed: " + car.getSpeed());
        car.setSpeed(250); // invalid
        car.setSpeed(150);
        System.out.println("New Speed: " + car.getSpeed());
    }
}