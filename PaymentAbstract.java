abstract class PaymentAbstract {
    abstract void pay(double amount);
}

class UPIAbstract extends PaymentAbstract {
    @Override
    void pay(double amount) {
        System.out.println("Paid $" + amount + " via UPI");
    }
}

class CreditCardAbstract extends PaymentAbstract {
    @Override
    void pay(double amount) {
        System.out.println("Paid $" + amount + " via Credit Card");
    }
}

class PaymentAbstractDemo {
    public static void main(String[] args) {
        PaymentAbstract upi = new UPIAbstract();
        PaymentAbstract card = new CreditCardAbstract();

        upi.pay(100.0);
        card.pay(200.0);
    }
}