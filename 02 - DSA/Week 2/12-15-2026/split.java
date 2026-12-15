public class split {
    public static void main(String[] args) {
        String s = "Python,Java,C++";
        System.out.println(s);
        String[] a = s.split(",");
        for (int i = 0; i < a.length; i++) {
            System.out.println(a[i]);
        }
    }

}
