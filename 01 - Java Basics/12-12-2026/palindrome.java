import java.util.Scanner;

public class palindrome {
    static int reverse(int n, int rev) {
        return (n == 0) ? rev : reverse(n / 10, rev * 10 + n % 10);
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = s.nextInt();

        System.out.println((n == reverse(n, 0)) ? "Palindrome" : "Not Palindrome");
        s.close();
    }
}
