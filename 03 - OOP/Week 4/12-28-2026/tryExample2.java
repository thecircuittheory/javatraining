public class tryExample2 {
    public static void main(String[] args) {
        int amount = 5000;
        int qty = 0;

        System.out.printf("Order process started\n");
        try {
            int price = amount / qty;
            System.out.printf("Price for item: %d\n", price);
        } catch (ArithmeticException e) {
            System.out.printf("Error: qty cannot be zero\n");
        }
        System.out.printf("Order details checked\n");
        System.out.printf("Program completed\n");
    }
}
