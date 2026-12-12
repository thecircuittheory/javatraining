import java.util.Scanner;

public class leetcode1295 {
    public static int count(int n) {
        int digits = 0;
        while (n > 0) {
            n /= 10;
            digits++;
        }
        return digits;
    }

    public static int isEven(int n) {
        return (n % 2 == 0) ? 1 : 0;
    }

    public static int findNumbers(int[] nums) {
        int result = 0;
        for (int n : nums) {
            result += isEven(count(n));
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int size = s.nextInt();
        int[] nums = new int[size];

        System.out.print("Enter elements: ");
        for (int i = 0; i < size; i++)
            nums[i] = s.nextInt();

        System.out.println("Result: " + findNumbers(nums));
        s.close();
    }
}
