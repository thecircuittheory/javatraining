public class stu {
    String n;
    int r;
    double m;

    void display() {
        System.out.printf("Name: %s\n", n);
        System.out.printf("Roll number: %d\n", r);
        System.out.printf("Marks: %.2f\n", m);
    }

    public static void main(String[] a) {
        stu s = new stu();
        s.n = "Pratheesh";
        s.r = 67;
        s.m = 95.5;
        s.display();
    }
}
