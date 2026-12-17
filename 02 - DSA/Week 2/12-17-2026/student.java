public class student {

    static void display(int a) {
        System.out.printf("%d\n", a);
    }

    static void display(int a, int b) {
        System.out.printf("%d %d\n", a, b);
    }

    void display(String a) {
        System.out.printf("%s\n", a);
    }

    void display(String a, String b) {
        System.out.printf("%s %s\n", a, b);
    }

    public static void main(String[] args) {
        display(10);
        display(10, 20);

        student s = new student();
        s.display("Ram");
        s.display("Ram", "Kumar");
    }
}
