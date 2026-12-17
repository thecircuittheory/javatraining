import java.util.Scanner;

public class calc {
    static int add(int a, int b) {
        return a + b;
    }

    static int sub(int a, int b) {
        return a - b;
    }

    static int mul(int a, int b) {
        return a * b;
    }

    static int div(int a, int b) {
        return a / b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.printf("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.printf("Addition: %d\n", add(a, b));
        System.out.printf("Subtraction: %d\n", sub(a, b));
        System.out.printf("Multiplication: %d\n", mul(a, b));
        System.out.printf("Division: %s\n", b == 0 ? "not possible" : div(a, b));
        sc.close();
    }
}
