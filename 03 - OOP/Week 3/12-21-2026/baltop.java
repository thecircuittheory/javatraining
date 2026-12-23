public class baltop {
    void calculateTotal(int a, int b) {
        int total = a + b;
        double average = (double) total / 2.0;

        System.out.printf("Ttl : %d\n", total);
        System.out.printf("Avg : %.2f\n", average);
    }

    public static void main(String[] args) {
        baltop s = new baltop();
        s.calculateTotal(85, 90);
    }
}
