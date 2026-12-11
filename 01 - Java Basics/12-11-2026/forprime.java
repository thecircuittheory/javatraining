import java.util.Scanner;

public class forprime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int prime = n > 1 ? 1 : 0;
        if (n > 1) {
            for (int i = 2; i <= n / i; i++) {
                if (n % i == 0) {
                    prime = 0;
                    break;
                }
            }
        }

        System.out.println(prime == 1 ? "Prime" : "Not Prime");
        sc.close();
    }
}
