interface Remote {
    void turnOn();
    void turnOff();
}

class TV implements Remote {
    @Override
    public void turnOn() {
        System.out.println("TV is turned on");
    }

    @Override
    public void turnOff() {
        System.out.println("TV is turned off");
    }
}

class AC implements Remote {
    @Override
    public void turnOn() {
        System.out.println("AC is turned on");
    }

    @Override
    public void turnOff() {
        System.out.println("AC is turned off");
    }
}

class RemoteDemo {
    public static void main(String[] args) {
        Remote tv = new TV();
        Remote ac = new AC();

        tv.turnOn();
        tv.turnOff();

        ac.turnOn();
        ac.turnOff();
    }
}