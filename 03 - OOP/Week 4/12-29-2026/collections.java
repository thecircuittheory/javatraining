import java.util.*;

public class collections {

    public static void main(String[] args) {
        ArrayList<Integer> m = new ArrayList<>();
        m.add(90);
        m.add(85);
        m.add(95);

        System.out.printf("Marks: %s\n", m);
        System.out.printf("First mark: %d\n", m.get(0));
        System.out.printf("Number of marks: %d\n", m.size());

        m.remove(1);
        System.out.printf("Marks after removal: %s\n", m);
    }
}
