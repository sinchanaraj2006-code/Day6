class ATMEncap {
    private double balance;
    private int pin;

    // Constructor
    ATMEncap(double balance, int pin) {
        this.balance = balance;
        this.pin = pin;
    }

    boolean validatePin(int enteredPin) {
        return enteredPin == pin;
    }

    void withdraw(int enteredPin, double amount) {
        if (validatePin(enteredPin)) {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
                System.out.println("Withdrawn: $" + amount);
            } else {
                System.out.println("Invalid amount or insufficient balance");
            }
        } else {
            System.out.println("Invalid PIN");
        }
    }

    double getBalance() {
        return balance;
    }

    public static void main(String[] args) {
        ATMEncap atm = new ATMEncap(1000.0, 1234);
        atm.withdraw(1234, 200.0);
        System.out.println("Balance: $" + atm.getBalance());
        atm.withdraw(1111, 100.0); // invalid pin
    }
}