import java.util.Scanner;

public class forsum {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter n : ");
        int n = s.nextInt();
        int t = 0;

        for (int i = 1; i <= n; i++) {
            t = t + i;
        }

        System.out.println(t);
        s.close();
    }

}
