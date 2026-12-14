import java.util.Scanner;

public class matmul {
    static Scanner s = new Scanner(System.in);

    static void ip(int[][] a, int r, int c) {
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                a[i][j] = s.nextInt();
    }

    static void mul(int[][] a, int[][] b, int[][] t, int r, int c, int k) {
        for (int i = 0; i < r; i++)
            for (int j = 0; j < k; j++)
                for (int p = 0; p < c; p++)
                    t[i][j] += a[i][p] * b[p][j];
    }

    static void disp(int[][] a, int r, int c) {
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++)
                System.out.print(a[i][j] + " ");
            System.out.println();
        }
    }

    public static void main(String[] args) {
        System.out.print("Rows of Mat A : ");
        int r1 = s.nextInt();
        System.out.print("Columns of Mat A : ");
        int c1 = s.nextInt();
        System.out.print("Rows of Mat B : ");
        int r2 = s.nextInt();
        System.out.print("Columns of Mat B : ");
        int c2 = s.nextInt();

        if (c1 != r2) {
            System.out.println("Not possible.");
            s.close();
            return;
        }

        int[][] a = new int[r1][c1];
        int[][] b = new int[r2][c2];
        int[][] t = new int[r1][c2];

        System.out.println("Mat A:");
        ip(a, r1, c1);

        System.out.println("Mat B:");
        ip(b, r2, c2);

        mul(a, b, t, r1, c1, c2);

        System.out.println("mul :");
        disp(t, r1, c2);

        s.close();
    }
}
