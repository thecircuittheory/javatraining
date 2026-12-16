import java.util.*;

public class maxx {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.printf("Enter rows and columns: ");
        int r = s.nextInt();
        int c = s.nextInt();
        int max = Integer.MIN_VALUE;

        System.out.printf("Enter %d integers: ", r * c);
        for (int i = 0; i < r * c; i++) {
            int x = s.nextInt();
            max = (x > max) ? x : max;
        }

        System.out.printf("Maximum value: %d%n", max);
        s.close();
    }
}
