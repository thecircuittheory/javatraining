import java.util.*;

public class mixing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        String[] numbers = input.split(" ");

        List<Integer> validNumbers = new ArrayList<>();
        boolean hasInvalidInputs = false;

        for (String num : numbers) {
            try {
                validNumbers.add(Integer.parseInt(num));
            } catch (NumberFormatException e) {
                hasInvalidInputs = true;
            }
        }
        if (hasInvalidInputs) {
            System.out.println("Exception: Invalid input found");
        }
        if (validNumbers.isEmpty()) {
            System.out.println("No valid integers to  calculate average");
        } else {
            double sum = 0;
            for (int number : validNumbers) {
                sum += number;
            }
            double average = sum / validNumbers.size();
            System.out.println("Average:" + average);
        }
        sc.close();
    }
}
