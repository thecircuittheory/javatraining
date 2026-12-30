import java.util.LinkedHashSet;

public class linkedhash {
    public static void main(String[] a) {
        LinkedHashSet<String> s = new LinkedHashSet<>();

        s.add("Java");
        s.add("Python");
        s.add("Java");
        s.add("rust");
        s.add("blood");

        System.out.printf(s.contains("Java") ? "Java is available.\n" : "Java is not available.\n");
        s.remove("Python");

        System.out.printf("Courses: %s\n", s);
        System.out.printf("Total courses: %d\n", s.size());
    }
}
