import java.util.Scanner;

public class oned {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = s.nextInt();
        int[] a = new int[n];

        System.out.println("Enter " + n + " numbers:");
        for (int i = 0; i < a.length; i++) {
            a[i] = s.nextInt();
        }

        for (int i = 1; i < a.length; i++) {
            a[i] = a[i] + a[i - 1];
        }

        s.close();
    }
}
