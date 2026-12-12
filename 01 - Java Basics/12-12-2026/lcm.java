import java.util.Scanner;

public class lcm {
    static int GCD(int a, int b) {
        return (b == 0) ? a : GCD(b, a % b);
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a: ");
        int a = s.nextInt();
        System.out.print("Enter b: ");
        int b = s.nextInt();

        System.out.println("LCM: " + (a / GCD(a, b)) * b);
        s.close();
    }
}
