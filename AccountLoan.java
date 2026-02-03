class Account {
    String accountNumber;

    // Constructor
    Account(String accountNumber) {
        this.accountNumber = accountNumber;
    }
}

class LoanAccount extends Account {
    double loanAmount;

    // Constructor
    LoanAccount(String accountNumber, double loanAmount) {
        super(accountNumber);
        this.loanAmount = loanAmount;
    }

    double calculateEMI() {
        // Simple EMI calculation: loanAmount / 12 (assuming 1 year)
        return loanAmount / 12;
    }

    public static void main(String[] args) {
        LoanAccount loan = new LoanAccount("12345", 12000.0);
        System.out.println("Account: " + loan.accountNumber);
        System.out.println("Loan Amount: $" + loan.loanAmount);
        System.out.println("Monthly EMI: $" + loan.calculateEMI());
    }
}