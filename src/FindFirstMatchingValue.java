import java.util.Scanner;

public class FindFirstMatchingValue {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = {5, 2, 8, 2, 7, 4, 6, 9};

        System.out.print("Enter a value to search:");
        int value = scanner.nextInt();
        int index = -1;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == value) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            System.out.println("Not found");
        } else {
            System.out.println("Index: " + index);
        }
        scanner.close();
    }
}