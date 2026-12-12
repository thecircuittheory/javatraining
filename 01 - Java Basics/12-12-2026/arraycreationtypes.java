public class arraycreationtypes {
    public static void main(String[] args) {
        int[] firstArray = new int[3];
        firstArray[0] = 10;
        firstArray[1] = 20;
        firstArray[2] = 30;

        int[] secondArray = { 10, 20, 30 };

        System.out.println("Array created with size:");
        for (int i = 0; i < 3; i++) {
            System.out.println(firstArray[i]);
        }

        System.out.println("Array created with values:");
        for (int i = 0; i < 3; i++) {
            System.out.println(secondArray[i]);
        }
    }
}
