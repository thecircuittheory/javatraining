import java.util.Scanner;

public class votecheck {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = s.nextLine();
        System.out.print("Enter your age: ");
        int age = s.nextInt();
        if (age >= 18)
            System.out.println(name + " is eligible to vote.");
        else
            System.out.println(name + " is not eligible to vote.");
        s.close();
    }

}
