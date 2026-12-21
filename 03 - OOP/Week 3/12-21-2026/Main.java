class marks {
    private int m = 90;

    public void disp() {
        System.out.printf("marks = %d", m);
    }
}

public class Main {
    public static void main(String[] args) {
        marks s1 = new marks();
        s1.disp();
    }
}
