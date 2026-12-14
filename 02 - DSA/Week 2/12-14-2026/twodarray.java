import java.util.Scanner;

public class twodarray {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int r = s.nextInt();

        System.out.print("Enter number of columns: ");
        int c = s.nextInt();

        int[][] a = new int[r][c];

        System.out.println("Enter " + (r * c) + " numbers:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                a[i][j] = s.nextInt();
            }
        }

        System.out.println("The 2D array is:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }

        s.close();
    }
}
