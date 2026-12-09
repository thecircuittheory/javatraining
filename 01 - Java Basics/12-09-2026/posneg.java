import java.util.Scanner;

public class posneg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter no :");
        int a = sc.nextInt();
        if (a > 0)
            System.out.println("+");
        else if (a < 0)
            System.out.println("-");
        else
            System.out.println("0");
        sc.close();
    }
}
