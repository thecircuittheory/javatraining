import java.util.Scanner;

public class scanner {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("name : ");
        String name = scanner.nextLine();
        System.out.print("fav color : ");
        String color = scanner.nextLine();
        System.out.print("age : ");
        int age = scanner.nextInt();
        System.out.println(name);
        System.out.println(color);
        System.out.println(age);
        scanner.close();
    }
}
