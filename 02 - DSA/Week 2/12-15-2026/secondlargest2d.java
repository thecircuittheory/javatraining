import java.util.Scanner;

public class secondlargest2d {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter number of rows :");
        int r = s.nextInt();
        System.out.print("Enter number of columns :");
        int c = s.nextInt();
        int[][] a = new int[r][c];
        System.out.println("Enter the matrix elements");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                a[i][j] = s.nextInt();
            }
        }

        int max = a[0][0];
        int secondLargest = Integer.MIN_VALUE;
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (a[i][j] > max) {
                    secondLargest = max;
                    max = a[i][j];
                    continue;
                }
                if (a[i][j] > secondLargest && a[i][j] < max) {
                    secondLargest = a[i][j];
                }
            }
        }

        System.out.println("Second largest element : " + secondLargest);
        s.close();
    }
}
