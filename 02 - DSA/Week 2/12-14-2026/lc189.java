import java.util.Scanner;

public class lc189 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        int n = s.nextInt();
        int[] nums = new int[n];
        int[] temp = new int[n];

        for (int i = 0; i < n; i++)
            nums[i] = s.nextInt();

        int k = s.nextInt();
        k = k % n;

        for (int i = 0; i < n; i++)
            temp[(i + k) % n] = nums[i];

        for (int i = 0; i < n; i++)
            System.out.print(temp[i] + " ");

        s.close();
    }
}
