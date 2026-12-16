public class methodz {
    static void greet() {
        System.out.printf("hello\nworld");
    }

    static int sum(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        greet();
        int a = 10;
        int b = 20;
        System.out.printf("\n%d + %d = %d", a, b, sum(a, b));
    }
}
