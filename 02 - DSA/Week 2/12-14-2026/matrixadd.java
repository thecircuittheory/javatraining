import java.util.Scanner;

public class matrixadd {
    static Scanner s = new Scanner(System.in);

    static void ip(int[][] a, int r, int c) {
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                a[i][j] = s.nextInt();
    }

    static void add(int[][] a, int[][] b, int[][] t, int r, int c) {
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                t[i][j] = a[i][j] + b[i][j];
    }

    static void disp(int[][] a, int r, int c) {
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++)
                System.out.print(a[i][j] + " ");
            System.out.println();
        }
    }

    public static void main(String[] args) {
        System.out.print("Rows : ");
        int r = s.nextInt();
        System.out.print("Colums : ");
        int c = s.nextInt();

        int[][] a = new int[r][c];
        int[][] b = new int[r][c];
        int[][] t = new int[r][c];

        System.out.println("Mat A:");
        ip(a, r, c);

        System.out.println("Mat B:");
        ip(b, r, c);

        add(a, b, t, r, c);

        System.out.println("sum :");
        disp(t, r, c);

        s.close();
    }
}
