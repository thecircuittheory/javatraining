import java.util.Scanner;

public class reverse {

    static int rev(int n, int r) {
        while (n != 0)
            return rev(n / 10, r * 10 + n % 10);

        return r;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = s.nextInt();
        System.out.print(rev(n, 0));
        s.close();
    }
}
