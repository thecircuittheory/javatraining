import java.util.Scanner;

public class dowhilesum {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter n : ");
        int d = s.nextInt();
        int sum = 0;
        int i = 1;
        do {
            sum = sum + i;
            i++;
        } while (i <= d);

        System.out.println(sum);
        s.close();
    }

}
