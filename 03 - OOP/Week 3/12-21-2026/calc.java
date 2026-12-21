import java.util.Scanner;

public class calc {
    calc(int a, int b) {
        System.out.printf("Addition: %d\n", a + b);
        System.out.printf("Subtraction: %d\n", a - b);
        System.out.printf("Multiplication: %d\n", a * b);
        System.out.printf("Division: %.2f\n", (double) a / b);
        System.out.printf("Modulus: %d\n", a % b);
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.printf("Enter two numbers: ");
        int a = s.nextInt();
        int b = s.nextInt();

        new calc(a, b);
        s.close();
    }
}
