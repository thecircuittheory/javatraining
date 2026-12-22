import java.util.Scanner;

public class encap {
    private double b;

    encap(double a) {
        if (a < 0)
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        b = a;
    }

    void deposit(double a) {
        if (a <= 0) {
            System.out.println("Deposit amount must be greater than zero.");
            return;
        }
        b += a;
        System.out.printf("Deposited: $%.2f%n", a);
    }

    void withdraw(double a) {
        if (a <= 0)
            System.out.println("Withdrawal amount must be greater than zero.");
        else if (a > b)
            System.out.println("Insufficient balance.");
        else {
            b -= a;
            System.out.printf("Withdrawn: $%.2f%n", a);
        }
    }

    void showBalance() {
        System.out.printf("Current balance: $%.2f%n", b);
    }

    public static void main(String[] a) {
        Scanner s = new Scanner(System.in);

        System.out.printf("Enter opening balance: ");
        double b = s.nextDouble();
        encap e = new encap(b);
        e.showBalance();

        System.out.printf("Enter deposit amount: ");
        e.deposit(s.nextDouble());

        System.out.printf("Enter withdrawal amount: ");
        e.withdraw(s.nextDouble());

        e.showBalance();
        s.close();
    }
}
