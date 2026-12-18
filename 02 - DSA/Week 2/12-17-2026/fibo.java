import java.util.Scanner;

public class fibo {
    static int fib(int n) {
        while (n != 0)
            return (n == 1) ? 1 : fib(n - 1) + fib(n - 2);
        return 0;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.printf("Enter number of terms: ");
        int terms = s.nextInt();

        for (int i = 0; i < terms; i++)
            System.out.printf("%d ", fib(i));

        s.close();
    }
}
