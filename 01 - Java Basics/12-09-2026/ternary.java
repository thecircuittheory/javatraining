import java.util.Scanner;

public class ternary {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("enter no :");
        int a = s.nextInt();
        System.out.println(a % 2 == 0 ? "Even" : "Odd");
        s.close();
    }
}
