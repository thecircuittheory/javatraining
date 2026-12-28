import java.util.Scanner;

public class sal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.printf("Enter account balance: ");
        double bal = sc.nextDouble();
        System.out.printf("Enter withdrawal amount: ");
        double amt = sc.nextDouble();

        if (amt > bal || amt <= 0)
            throw new IllegalArgumentException("Invalid withdrawal amount");

        System.out.printf("Remaining balance: %.2f\n", bal - amt);
        sc.close();
    }
}
