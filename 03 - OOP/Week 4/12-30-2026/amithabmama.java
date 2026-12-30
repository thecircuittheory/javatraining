import java.util.Scanner;

public class amithabmama {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String[] h = new String[5];

        for (int i = 0; i < h.length; i++) {
            System.out.print("Enter hero " + (i + 1) + ": ");
            h[i] = s.nextLine();
        }

        System.out.print("Heroes forward: ");
        for (int i = 0; i < h.length; i++) {
            System.out.print(h[i] + " ");
        }

        System.out.print("Heroes backward: ");
        for (int i = h.length - 1; i >= 0; i--) {
            System.out.print(h[i] + " ");
        }

        s.close();
    }
}
