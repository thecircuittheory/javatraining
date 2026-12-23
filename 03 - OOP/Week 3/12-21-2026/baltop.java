class student {
    void calculateTotal(int a, int b) {
        int total = a + b;
        double average = total / 2.0;

        System.out.printf("Total marks: %d%n", total);
        System.out.printf("Average marks: %.2f%n", average);
    }

    public static void main(String[] args) {
        student s = new student();
        s.calculateTotal(85, 90);
    }
}
