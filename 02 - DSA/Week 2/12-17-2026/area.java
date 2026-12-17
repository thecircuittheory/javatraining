import java.util.Scanner;

public class area {
    static double areaa(double r) {
        return 3.14 * r * r;
    }

    static float areaa(float l, float w) {
        return l * w;
    }

    static float areaa(float s) {
        return s * s;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.printf("Enter radius, length, width, and square side: ");
        float r = sc.nextFloat();
        float l = sc.nextFloat();
        float w = sc.nextFloat();
        float s = sc.nextFloat();
        System.out.printf("Circle: %.2f\n", areaa((double) r));
        System.out.printf("Rectangle: %.2f\n", areaa(l, w));
        System.out.printf("Square: %.2f\n", areaa(s));
        sc.close();
    }
}
