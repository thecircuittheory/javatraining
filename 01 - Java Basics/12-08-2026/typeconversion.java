public class typeconversion {
    public static void main(String[] args) {
        long a = 10;
        float b = a;
        System.out.println("long : " + a);
        System.out.println("float : " + b);

        float c = 3.14f;
        long d = (long) c;
        System.out.println("float : " + c);
        System.out.println("long : " + d);
    }
}
