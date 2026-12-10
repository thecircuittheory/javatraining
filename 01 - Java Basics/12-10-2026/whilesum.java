import java.util.Scanner;

public class whilesum {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter n:");
        int n = s.nextInt();
        int i = 1, sum = 0;

        while (i <= n) {
            sum = sum + (2 * i);
            i++;
        }

        System.out.println(sum);
        s.close();
    }
}
