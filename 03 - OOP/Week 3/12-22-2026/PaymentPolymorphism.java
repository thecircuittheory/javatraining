class Payment {
    double amount;

    Payment(double amount) {
        this.amount = amount;
    }

    void processPayment() {
    }
}

class UPIPayment extends Payment {
    UPIPayment(double amount) {
        super(amount);
    }

    @Override
    void processPayment() {
        System.out.println("UPI Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Payment completed using UPI");
        System.out.println();
    }
}

class CreditCardPayment extends Payment {
    CreditCardPayment(double amount) {
        super(amount);
    }

    @Override
    void processPayment() {
        System.out.println("Credit Card Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Payment completed using Credit Card");
        System.out.println();
    }
}

class CashPayment extends Payment {
    CashPayment(double amount) {
        super(amount);
    }

    @Override
    void processPayment() {
        System.out.println("Cash Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Payment completed using Cash");
    }
}

public class PaymentPolymorphism {
    public static void main(String[] args) {
        Payment upi = new UPIPayment(1500);
        Payment creditCard = new CreditCardPayment(2500);
        Payment cash = new CashPayment(500);

        upi.processPayment();
        creditCard.processPayment();
        cash.processPayment();
    }
}
