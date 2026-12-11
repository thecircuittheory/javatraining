import java.util.Scanner;

public class pyramid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows: ");
        int rows = sc.nextInt();
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= rows + i - 1; j++)
                System.out.print(j <= rows - i ? " " : "*");
            System.out.println();
        }
        sc.close();
    }
}
