abstract class payment {
    String method;

    payment(String method) {
        this.method = method;
    }

    abstract void pay();
}

class UPIPayment extends payment {
    UPIPayment() {
        super("UPI");
    }

    @Override
    void pay() {
        System.out.println("Payment method:" + method);
    }
}

class Netbanking extends payment {
    Netbanking() {
        super("Netbanking");
    }

    @Override
    void pay() {
        System.out.println("Payment method:" + method);
    }
}

class Creditcard extends payment {
    Creditcard() {
        super("Creditcard");
    }

    @Override
    void pay() {
        System.out.println("Payment method:" + method);
    }
}

public class abstract_bank {
    public static void main(String[] args) {
        UPIPayment u = new UPIPayment();
        Netbanking n = new Netbanking();
        Creditcard c = new Creditcard();
        u.pay();
        n.pay();
        c.pay();
    }
}