import java.util.*;

public class maxx {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int r = s.nextInt();
        int c = s.nextInt();
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < r * c; i++) {
            int x = s.nextInt();
            max = (x > max) ? x : max;
        }

        System.out.println(max);
        s.close();
    }
}
