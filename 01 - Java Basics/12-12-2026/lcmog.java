import java.util.Scanner;

public class lcmog {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a: ");
        int a = s.nextInt();
        System.out.print("Enter b: ");
        int b = s.nextInt();

        long lcm = (a > b) ? a : b;

        while (lcm % a != 0 || lcm % b != 0) {
            lcm++;
        }

        System.out.println("LCM: " + lcm);
        s.close();
    }
}
