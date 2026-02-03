class VehicleOverride {
    void start() {
        System.out.println("Vehicle is starting");
    }
}

class CarOverride extends VehicleOverride {
    @Override
    void start() {
        System.out.println("Car is starting with key");
    }
}

class BikeOverride extends VehicleOverride {
    @Override
    void start() {
        System.out.println("Bike is starting with kick");
    }
}

class VehicleStartDemo {
    public static void main(String[] args) {
        VehicleOverride[] vehicles = { new CarOverride(), new BikeOverride() };

        for (VehicleOverride v : vehicles) {
            v.start();
        }
    }
}