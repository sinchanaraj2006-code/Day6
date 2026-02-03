interface BankService {
    void deposit(double amount);
    void withdraw(double amount);
}

class SavingsAccountInterface implements BankService {
    double balance = 1000.0;

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited $" + amount + " to Savings. Balance: $" + balance);
    }

    @Override
    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn $" + amount + " from Savings. Balance: $" + balance);
        } else {
            System.out.println("Insufficient balance in Savings");
        }
    }
}

class CurrentAccountInterface implements BankService {
    double balance = 2000.0;

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited $" + amount + " to Current. Balance: $" + balance);
    }

    @Override
    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn $" + amount + " from Current. Balance: $" + balance);
        } else {
            System.out.println("Insufficient balance in Current");
        }
    }
}

class BankServiceDemo {
    public static void main(String[] args) {
        BankService savings = new SavingsAccountInterface();
        BankService current = new CurrentAccountInterface();

        savings.deposit(500.0);
        savings.withdraw(200.0);

        current.deposit(1000.0);
        current.withdraw(300.0);
    }
}