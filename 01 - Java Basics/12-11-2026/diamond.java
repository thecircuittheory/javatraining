import java.util.Scanner;

public class diamond {
    public static void main(String[] a) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter rows: ");
        int r = s.nextInt();

        for (int i = 1; i <= r; i++) {
            for (int j = 1; j <= r - i; j++)
                System.out.print(" ");
            for (int k = 1; k <= 2 * i - 1; k++)
                System.out.print("*");
            System.out.println();
        }

        for (int i = r - 1; i >= 1; i--) {
            for (int j = 1; j <= r - i; j++)
                System.out.print(" ");
            for (int k = 1; k <= 2 * i - 1; k++)
                System.out.print("*");
            System.out.println();
        }

        s.close();
    }
}
