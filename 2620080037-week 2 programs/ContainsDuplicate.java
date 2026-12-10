import java.util.Scanner;

public class ContainsDuplicate {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("How many numbers do you want to enter? ");
        int size = input.nextInt();

        int[] numbers = new int[size];
        System.out.println("Enter " + size + " numbers:");
        for (int i = 0; i < size; i++) {
            numbers[i] = input.nextInt();
        }

        boolean foundDuplicate = false;

        // Compare each number with every number after it
        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j < size; j++) {
                if (numbers[i] == numbers[j]) {
                    foundDuplicate = true;
                    break;
                }
            }
            if (foundDuplicate) {
                break;
            }
        }

        if (foundDuplicate) {
            System.out.println("Result: true (At least one duplicate was found!)");
        } else {
            System.out.println("Result: false (All numbers are unique.)");
        }

        input.close();
    }
}