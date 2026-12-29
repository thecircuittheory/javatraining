import java.util.ArrayList;

public class listoperations {
    public static void main(String[] args) {
        ArrayList<Integer> n = new ArrayList<>();
        n.add(10);
        n.add(20);
        n.add(30);
        n.add(40);
        n.add(50);
        n.add(60);

        System.out.printf("Original elements: %s\n", n);

        n.set(1, 25);
        System.out.printf("After updating the second element: %s\n", n);

        System.out.printf("Does the list contain 30? %b\n", n.contains(30));
        System.out.printf("Does the list contain 70? %b\n", n.contains(70));

        n.remove(3);
        System.out.printf("Final elements: %s\n", n);
    }
}
