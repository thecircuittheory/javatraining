import java.util.Scanner;

public class grade {
    public static void main(String[] args) {
        System.out.print("Enter marks: ");
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();

        if (m >= 90)
            System.out.println("A");
        else if (m >= 80)
            System.out.println("B");
        else if (m >= 70)
            System.out.println("C");
        else if (m >= 60)
            System.out.println("D");
        else
            System.out.println("F");

        sc.close();
    }
}
