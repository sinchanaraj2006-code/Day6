class BankAccountEncap {
    private double balance;

    // Constructor
    BankAccountEncap(double initialBalance) {
        this.balance = initialBalance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        } else {
            System.out.println("Deposit amount must be positive");
        }
    }

    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: $" + amount);
        } else {
            System.out.println("Invalid amount or insufficient balance");
        }
    }

    double getBalance() {
        return balance;
    }

    public static void main(String[] args) {
        BankAccountEncap account = new BankAccountEncap(1000.0);
        account.deposit(500.0);
        account.withdraw(200.0);
        System.out.println("Balance: $" + account.getBalance());
    }
}