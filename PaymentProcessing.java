class Payment {
    void processPayment(double amount) {
        System.out.println("Processing payment of $" + amount);
    }
}

class UPI extends Payment {
    @Override
    void processPayment(double amount) {
        System.out.println("Processing UPI payment of $" + amount);
    }
}

class CreditCard extends Payment {
    @Override
    void processPayment(double amount) {
        System.out.println("Processing Credit Card payment of $" + amount);
    }
}

class PaymentDemo {
    public static void main(String[] args) {
        Payment[] payments = { new UPI(), new CreditCard() };

        for (Payment p : payments) {
            p.processPayment(100.0);
        }
    }
}