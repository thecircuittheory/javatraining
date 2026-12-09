import java.util.Scanner;

public class oddeven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter no: ");
        int n = sc.nextInt();
        if (n == 1)
            System.out.println("nether odd nor even");
        else if (n % 2 == 0)
            System.out.println(n + " is even");
        else
            System.out.println(n + " is odd");
        sc.close();
    }

}
