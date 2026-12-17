public class passbyvalobj {
    static class st {
        String n;
    }

    static void cn(st s) {
        s.n = "pratheesh";
    }

    public static void main(String[] args) {
        st s1 = new st();
        s1.n = "praneeth";
        System.out.print("Before: " + s1.n);
        cn(s1);
        System.out.println("\nAfter: " + s1.n);
    }
}
