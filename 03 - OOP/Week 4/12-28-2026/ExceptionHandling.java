import java.io.*;

class ExceptionHandling {
    public static void main(String[] args) {
        int a = 10, b = 0;
        try {
            int c = a / b;
            System.out.printf("%d", c);
        } catch (ArithmeticException e) {
            System.out.printf("Cannot divide by zero");
        } finally {
            System.out.printf("\nProgram completed");
        }
    }
}
