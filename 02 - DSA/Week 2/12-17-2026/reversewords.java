import java.util.Scanner;

public class reversewords {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.printf("Enter a string: ");
        String a = s.nextLine();
        String[] w = a.split(" ");

        for (int i = w.length - 1; i >= 0; i--)
            System.out.printf("%s ", w[i]);

        s.close();
    }
}
