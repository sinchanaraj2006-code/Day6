class Bank {
    double balance;

    // Constructor
    Bank(double balance) {
        this.balance = balance;
    }
}

class SavingsAccount extends Bank {
    // Constructor
    SavingsAccount(double balance) {
        super(balance);
    }

    void addInterest() {
        double interest = balance * 0.05; // 5% interest
        balance += interest;
        System.out.println("Interest added: $" + interest);
    }
}

class CurrentAccount extends Bank {
    // Constructor
    CurrentAccount(double balance) {
        super(balance);
    }

    void deductCharges() {
        double charges = 10.0; // fixed charges
        if (balance >= charges) {
            balance -= charges;
            System.out.println("Charges deducted: $" + charges);
        } else {
            System.out.println("Insufficient balance for charges");
        }
    }

    public static void main(String[] args) {
        SavingsAccount savings = new SavingsAccount(1000.0);
        savings.addInterest();
        System.out.println("Savings Balance: $" + savings.balance);

        CurrentAccount current = new CurrentAccount(500.0);
        current.deductCharges();
        System.out.println("Current Balance: $" + current.balance);
    }
}