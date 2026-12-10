import java.util.Scanner;

public class digitsrecterwhile {
    static int count(int n, int x) {
        while (x != 0) {
            int d = x % 10;
            return (d != 0 && n % d == 0 ? 1 : 0) + count(n, x / 10);
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = s.nextInt();

        System.out.println(count(n, n));
        s.close();
    }
}
