abstract class AbstractPayment {
    String method;

    AbstractPayment(String method) {
        this.method = method;
    }

    abstract void pay();
}

class AbstractUPIPayment extends AbstractPayment {
    AbstractUPIPayment() {
        super("UPI");
    }

    @Override
    void pay() {
        System.out.println("Payment method:" + method);
    }
}

class Netbanking extends AbstractPayment {
    Netbanking() {
        super("Netbanking");
    }

    @Override
    void pay() {
        System.out.println("Payment method:" + method);
    }
}

class Creditcard extends AbstractPayment {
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
        AbstractUPIPayment u = new AbstractUPIPayment();
        Netbanking n = new Netbanking();
        Creditcard c = new Creditcard();
        u.pay();
        n.pay();
        c.pay();
    }
}