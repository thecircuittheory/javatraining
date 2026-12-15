public class strings {
    public static void main(String[] args) {
        String a = "praneeth ";
        String b = new String("pratheesh");
        String c = "praneeth ";
        String d = new String("pratheesh");

        System.out.println(a + " " + c);
        System.out.println(b + " " + d);
        System.out.println(a.concat(b));

        System.out.println("Length of a: " + a.length());
        System.out.println("First character of a: " + a.charAt(0));
        System.out.println("Last character of a: " + a.charAt(a.length() - 1));
        System.out.println("Index of 'n' in a: " + a.indexOf('n'));
        System.out.println("Substring of b: " + b.substring(0, 4));
        System.out.println("Uppercase b: " + b.toUpperCase());
        System.out.println("Lowercase b: " + b.toLowerCase());
        System.out.println("Contains 'the' in b: " + b.contains("the"));
        System.out.println("Index of 'e' in b: " + b.indexOf('e'));
        System.out.println("Last index of 'e' in b: " + b.lastIndexOf('e'));
        System.out.println("Does b start with 'pra': " + b.startsWith("pra"));
        System.out.println("Does b end with 'sh': " + b.endsWith("sh"));
        System.out.println("a equals c: " + a.equals(c));
        System.out.println("b equals d: " + b.equals(d));
    }
}
