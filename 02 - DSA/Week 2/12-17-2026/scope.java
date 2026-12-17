public class scope {
    static int a = 10;

    static void m() {
        int b = 20;
        System.out.println(a);
        System.out.println(b);
    }

    public static void main(String[] args) {
        int c = 30;
        m();
        System.out.println(c);

        {
            int d = 40;
            System.out.println(d);
        }
    }
}
