import java.util.Scanner;

public class eo {
    static void checkOddEven(int n) {
        System.out.printf("%d is %s\n", n, n % 2 == 0 ? "even" : "odd");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.printf("Enter an integer: ");
        int n = sc.nextInt();
        checkOddEven(n);
        sc.close();
    }
}
