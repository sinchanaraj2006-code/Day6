abstract class VehicleAbstract {
    abstract void start();
}

class CarAbstract extends VehicleAbstract {
    @Override
    void start() {
        System.out.println("Car starts with key");
    }
}

class BikeAbstract extends VehicleAbstract {
    @Override
    void start() {
        System.out.println("Bike starts with kick");
    }
}

class VehicleAbstractDemo {
    public static void main(String[] args) {
        VehicleAbstract car = new CarAbstract();
        VehicleAbstract bike = new BikeAbstract();

        car.start();
        bike.start();
    }
}