class Temperature {
    private double celsius;

    // Constructor
    Temperature(double celsius) {
        setCelsius(celsius);
    }

    void setCelsius(double value) {
        if (value >= -273.15) {
            this.celsius = value;
        } else {
            System.out.println("Temperature cannot be below absolute zero (-273.15°C)");
        }
    }

    double getCelsius() {
        return celsius;
    }

    public static void main(String[] args) {
        Temperature temp = new Temperature(25.0);
        System.out.println("Temperature: " + temp.getCelsius() + "°C");
        temp.setCelsius(-300.0); // invalid
        temp.setCelsius(0.0);
        System.out.println("New Temperature: " + temp.getCelsius() + "°C");
    }
}