import java.util.Scanner;

public class reverse {

    static int revs(int n, int r) {
        while (n != 0)
            return revs(n / 10, r * 10 + n % 10);

        return r;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int n = s.nextInt();
        System.out.print(revs(n, 0));
        s.close();
    }
}
