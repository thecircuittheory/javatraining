public class overloading {

    static int sub(int a, int b) {
        return a - b;
    }

    static int sub(int a, int b, int c) {
        return a - b - c;
    }

    public static void main(String[] args) {
        System.out.printf("Total diff is %d\n", sub(20, 10));
        System.out.printf("Total diff is %d\n", sub(50, 20, 30));
    }
}
