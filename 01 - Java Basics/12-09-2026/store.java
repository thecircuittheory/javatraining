import java.util.Scanner;

public class store {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Enter the purchase amount: ");
        int price = s.nextInt();

        if (price >= 5000) {
            System.out.print("Do you own premium? [1 for yes, 0 for no]: ");
            int prem = s.nextInt();

            if (prem == 1)
                System.out.println("20% discount applied.\nFinal bill: " + (price - price * 0.2));
            else
                System.out.println("10% discount applied.\nFinal bill: " + (price - price * 0.1));
        } else if (price >= 2000)
            System.out.println("5% discount applied.\nFinal bill: " + (price - price * 0.05));
        else
            System.out.println("No discount available.\nFinal bill: " + price);

        s.close();
    }
}
