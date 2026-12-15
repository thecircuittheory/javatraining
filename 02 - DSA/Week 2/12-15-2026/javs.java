public class javs {
    public static void main(String[] args) {
        String text = "java python java";

        System.out.println("Original: " + text);
        System.out.println("replace(): " + text.replace("java", "python"));
        System.out.println("replaceFirst(): " + text.replaceFirst("java", "python"));
        System.out.println("replaceAll(): " + text.replaceAll("java", "python"));
    }
}
