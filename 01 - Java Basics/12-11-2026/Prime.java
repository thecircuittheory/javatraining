import java.util.Scanner;

public class Prime {
    static int isprime(int n, int i) {
        while (i <= n / i)
            return n % i == 0 ? 0 : isprime(n, i + 1);

        return n > 1 ? 1 : 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number to check prime :");
        int n = sc.nextInt();

        System.out.println(isprime(n, 2) == 1 ? "Prime" : "Not Prime");
        sc.close();
    }
}
