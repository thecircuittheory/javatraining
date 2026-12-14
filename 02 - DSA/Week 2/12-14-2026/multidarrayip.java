import java.util.Scanner;

public class multidarrayip {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of blocks: ");
        int blocks = scanner.nextInt();
        System.out.print("Enter rows in each block: ");
        int rows = scanner.nextInt();
        System.out.print("Enter columns in each row: ");
        int columns = scanner.nextInt();

        int[][][] a = new int[blocks][rows][columns];

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                for (int k = 0; k < a[i][j].length; k++) {
                    a[i][j][k] = scanner.nextInt();
                }
            }
        }

        scanner.close();

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                for (int k = 0; k < a[i][j].length; k++) {
                    System.out.print(a[i][j][k] + " ");
                }
                System.out.println();
            }
            System.out.println("Next Block : ");
        }
    }
}
