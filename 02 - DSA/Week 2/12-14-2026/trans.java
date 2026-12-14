import java.util.Scanner;

public class trans {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Rows: ");
        int r = s.nextInt();
        System.out.print("Columns: ");
        int c = s.nextInt();

        int[][] a = new int[r][c];
        int[][] t = new int[c][r];

        System.out.println("Enter " + (r * c) + " numbers:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                a[i][j] = s.nextInt();
                t[j][i] = a[i][j];
            }
        }

        System.out.println("Transpose:");
        for (int i = 0; i < c; i++) {
            for (int j = 0; j < r; j++) {
                System.out.print(t[i][j] + " ");
            }
            System.out.println();
        }

        s.close();
    }

}
