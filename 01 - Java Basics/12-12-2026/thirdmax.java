import java.util.Scanner;

public class thirdmax {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int size = s.nextInt();
        int[] nums = new int[size];

        System.out.print("Enter elements: ");
        for (int i = 0; i < size; i++)
            nums[i] = s.nextInt();

        long a = Long.MIN_VALUE, b = a, c = a;

        for (int n : nums) {
            if (n == a || n == b || n == c)
                continue;

            c = n > a ? b : n > b ? b : n > c ? n : c;
            b = n > a ? a : n > b ? n : b;
            a = n > a ? n : a;
        }

        System.out.println("Third Max: " + (c == Long.MIN_VALUE ? a : c));
        s.close();
    }
}
