import java.util.Scanner;

public class area {
    static double areaa(double r) {
        return 3.14 * r * r;
    }

    static double areaa(double l, double w) {
        return l * w;
    }

    static double areaa(int s) {
        return s * s;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.printf("Enter radius, length, width, and square side: ");
        double r = sc.nextDouble();
        double l = sc.nextDouble();
        double w = sc.nextDouble();
        int s = sc.nextInt();
        System.out.printf("Circle: %.2f\n", areaa(r));
        System.out.printf("Rectangle: %.2f\n", areaa(l, w));
        System.out.printf("Square: %.2f\n", areaa(s));
        sc.close();
    }
}
