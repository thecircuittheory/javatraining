import java.util.Scanner;

public class leet1047 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.printf("Enter the string: ");
        String a = s.nextLine();
        s.close();

        StringBuilder r = new StringBuilder();

        for (int i = 0; i <= a.length() - 1; i++) {
            if (r.length() > 0 && r.charAt(r.length() - 1) == a.charAt(i)) {
                r.deleteCharAt(r.length() - 1);
                continue;
            }
            r.append(a.charAt(i));
        }

        System.out.printf("After duplicate removals: %s\n", r);
    }
}
