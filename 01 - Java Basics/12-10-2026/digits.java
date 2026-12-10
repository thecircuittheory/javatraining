import java.util.Scanner;

public class digits {
    static int count(int n, int x) {
        return x == 0 ? 0 : (n % (x % 10) == 0 ? 1 : 0) + count(n, x / 10);
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = s.nextInt();

        System.out.println(count(n, n));
        s.close();
    }
}
