import java.util.Scanner;

public class ebill {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter units consumed: ");
        int a = s.nextInt();
        double bill;

        if (a <= 100)
            bill = 0;
        else if (a <= 200)
            bill = (a - 100) * 2;
        else if (a <= 300)
            bill = 200 + (a - 200) * 3;
        else
            bill = 500 + (a - 300) * 5;

        System.out.println("EB Bill: Rs. " + bill);
        s.close();
    }
}
