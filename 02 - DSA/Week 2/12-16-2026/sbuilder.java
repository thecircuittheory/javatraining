public class sbuilder {

    public static void main(String[] args) {
        StringBuilder n = new StringBuilder("enchanted golden");

        System.out.printf("using append: %s\n", n.append(" apple"));
        System.out.printf("using insert: %s\n", n.insert(10, "beautiful "));
        System.out.printf("using replace: %s\n", n.replace(20, 26, "silver"));
        System.out.printf("using delete: %s\n", n.delete(10, 20));

        System.out.printf("using charAt: %c\n", n.charAt(0));
        n.setCharAt(0, 'E');
        System.out.printf("using setCharAt: %s\n", n);

        System.out.printf("using length: %d\n", n.length());
        System.out.printf("using capacity: %d\n", n.capacity());

        n.append("!");
        System.out.printf("using append: %s\n", n);
        System.out.printf("using deleteCharAt: %s\n", n.deleteCharAt(n.length() - 1));

        System.out.printf("using reverse: %s\n", n.reverse());
    }
}
