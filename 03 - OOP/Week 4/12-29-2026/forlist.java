import java.util.ArrayList;

public class forlist {
    public static void main(String[] args) {
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(90);
        marks.add(85);
        marks.add(95);

        System.out.printf("Marks: %s\n", marks);
        System.out.printf("First mark: %d\n", marks.get(0));
        System.out.printf("Index of 95: %d\n", marks.indexOf(95));
        System.out.printf("Contains 85: %b\n", marks.contains(85));
        System.out.printf("Number of marks: %d\n", marks.size());

        marks.set(1, 88);
        marks.add(100);
        marks.remove(0);
        System.out.printf("Marks after set, add, and remove: %s\n", marks);

        for (int mark : marks) {
            System.out.printf("%d\n", mark);
        }
    }
}
