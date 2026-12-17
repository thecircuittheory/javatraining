public class stu {
    String n;
    int r;
    double m;

    void display() {
        System.out.println("Name: " + n);
        System.out.println("Roll number: " + r);
        System.out.println("Marks: " + m);
    }

    public static void main(String[] a) {
        stu s = new stu();
        s.n = "Pratheesh";
        s.r = 67;
        s.m = 95.5;
        s.display();
    }
}
