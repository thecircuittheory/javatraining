import java.util.HashSet;

public class hash {
    public static void main(String[] a) {
        HashSet<String> s = new HashSet<>();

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
