class PrintOverload {
    void print(int number) {
        System.out.println("Number: " + number);
    }

    void print(String message) {
        System.out.println("Message: " + message);
    }

    void print(int number, String message) {
        System.out.println("Number: " + number + ", Message: " + message);
    }

    public static void main(String[] args) {
        PrintOverload p = new PrintOverload();
        p.print(42);
        p.print("Hello");
        p.print(42, "Hello");
    }
}