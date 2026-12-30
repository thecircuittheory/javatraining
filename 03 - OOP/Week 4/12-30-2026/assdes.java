import java.util.TreeSet;

public class assdes {
    public static void main(String[] a) {
        TreeSet<Integer> p = new TreeSet<>();

        p.add(500);
        p.add(120);
        p.add(750);
        p.add(300);
        p.add(950);

        System.out.printf("Casual order: %s\n", p);
        System.out.printf("Ascending order: %s\n", p);
        System.out.printf("Descending order: %s\n", p.descendingSet());
        System.out.printf("Smallest price: %d\n", p.first());
        System.out.printf("Largest price: %d\n", p.last());
    }
}
