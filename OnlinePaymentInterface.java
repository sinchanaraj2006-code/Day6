interface OnlinePayment {
    void processPayment(double amount);
}

class Paytm implements OnlinePayment {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing payment of $" + amount + " via Paytm");
    }
}

class GooglePay implements OnlinePayment {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing payment of $" + amount + " via Google Pay");
    }
}

class OnlinePaymentDemo {
    public static void main(String[] args) {
        OnlinePayment paytm = new Paytm();
        OnlinePayment gpay = new GooglePay();

        paytm.processPayment(50.0);
        gpay.processPayment(75.0);
    }
}