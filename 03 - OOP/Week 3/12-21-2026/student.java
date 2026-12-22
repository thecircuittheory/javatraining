public class student {
    String name = "Chicken Rige 1/2";

    void show() {
        System.out.printf("%s\n", name);
    }

    void calldisp() {
        show();
    }

    public static void main(String[] args) {
        student s1 = new student();
        s1.calldisp();
    }
}
