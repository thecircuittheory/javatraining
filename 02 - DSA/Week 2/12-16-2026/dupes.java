import java.util.*;

public class dupes {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.printf("Enter size: ");
        int n = s.nextInt();

        Set<Integer> set = new LinkedHashSet<>();

        System.out.printf("Enter elements: ");
        for (int i = 0; i < n; i++) {
            int x = s.nextInt();
            if (set.add(x) == false)
                System.out.printf("Duplicate: %d\n", x);
        }

        System.out.printf("Unique: %s\n", set);
        s.close();
    }
}
