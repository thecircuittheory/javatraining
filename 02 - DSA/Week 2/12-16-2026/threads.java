public class threads {
    public static void main(String[] args) {
        StringBuffer z = new StringBuffer("netherite");

        System.out.printf("using append: %s\n", z.append(" ingot"));
        System.out.printf("using insert: %s\n", z.insert(0, "Minecraft "));
        System.out.printf("using replace: %s\n", z.replace(10, 19, "Netherite"));
        System.out.printf("using delete: %s\n", z.delete(0, 10));

        System.out.printf("using charAt: %c\n", z.charAt(10));
        z.setCharAt(10, 'I');
        System.out.printf("using setCharAt: %s\n", z);

        System.out.printf("using length: %d\n", z.length());
        System.out.printf("using capacity: %d\n", z.capacity());

        z.append("!");
        System.out.printf("using append: %s\n", z);
        System.out.printf("using deleteCharAt: %s\n", z.deleteCharAt(z.length() - 1));

        System.out.printf("using reverse: %s\n", z.reverse());
    }
}
