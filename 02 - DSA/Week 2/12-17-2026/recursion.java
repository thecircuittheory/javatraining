public class recursion {
    static void disp(int n) {
        if (n == 0)
            return;
        else {
            System.out.printf("%d ", n);
            disp(n - 1);
        }
    }

    public static void main(String[] args) {
        disp(5);
    }
}
