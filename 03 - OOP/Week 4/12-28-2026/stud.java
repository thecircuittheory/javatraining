import java.util.Scanner;

public class stud {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.printf("Enter marks: ");
            int m = sc.nextInt();
            try {
                if (m < 0 || m > 100) {
                    throw new InvalidMarksException();
                }
                System.out.printf(m >= 35 ? "Pass\n" : "Fail\n");
            } catch (InvalidMarksException e) {
                System.out.printf("Invalid marks: %s\n", e.getMessage());
            }
        }
    }
}

class InvalidMarksException extends Exception {
    InvalidMarksException() {
        super("marks must be between 0 and 100");
    }
}
