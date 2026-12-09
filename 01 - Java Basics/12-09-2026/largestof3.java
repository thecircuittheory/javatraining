import java.util.Scanner;

public class largestof3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter  a: ");
        int a = sc.nextInt();
        System.out.print("Enter  b: ");
        int b = sc.nextInt();
        System.out.print("Enter  c: ");
        int c = sc.nextInt();
        if (a > b && a > c)
            System.out.println(a + " is largest");
        else if (b > a && b > c)
            System.out.println(b + " is largest");
        else if (c > a && c > b)
            System.out.println(c + " is largest");
        else
            System.out.println("all are equal");
        sc.close();
    }

}
