public class poly {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }

    double add(double a, double b, double c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        poly p = new poly();

        System.out.printf("Integer sum: %d%n", p.add(10, 20));
        System.out.printf("Integer sum: %d%n", p.add(10, 20, 30));
        System.out.printf("Double sum: %.1f%n", p.add(10.5, 20.5));
        System.out.printf("Double sum: %.1f%n", p.add(10.5, 20.5, 30.5));
    }
}
