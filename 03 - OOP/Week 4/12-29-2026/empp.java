import java.util.*;

public class empp {
    public static void main(String[] args) {
        ArrayList<Integer> sal = new ArrayList<>();
        int t = 0;
        Scanner s = new Scanner(System.in);
        System.out.printf("Enter the number of employee: ");
        int n = s.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.printf("Enter salary %d: ", (i + 1));
            sal.add(s.nextInt());
            if (sal.get(i) == 25000)
                t = 1;
        }
        System.out.printf("Salary List = %s\n", sal);
        System.out.printf(t == 1 ? "25k exist" : "25k doesnt exist");
        s.close();
    }
}
