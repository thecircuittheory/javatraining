import java.util.Scanner;

class armstrong {
    static int sum(int n, int d) {
        return n == 0 ? 0 : (int) Math.pow(n % 10, d) + sum(n / 10, d);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number :");
        int n = sc.nextInt();
        int t = n;
        int d = 0;
        while (t > 0) {
            d++;
            t = t / 10;
        }
        System.out.println(n >= 0 && n == sum(n, d) ? "Armstrong" : "Not Armstrong");
        sc.close();
    }
}
