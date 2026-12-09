public class logical {
    public static void main(String[] args) {
        int attendance = 75;
        boolean feePaid = true;
        System.out.println((attendance >= 75 && feePaid));

        boolean hasid = false;
        boolean haspass = true;

        System.out.println((hasid || haspass));

        boolean isabsent = false;
        System.out.println((!isabsent));
    }
}
