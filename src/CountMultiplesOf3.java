import java.util.Scanner;

public class CountMultiplesOf3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[10];
        int count = 0;

        System.out.print("Enter 10 integers:");

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = scanner.nextInt();

            if (numbers[i] % 3 == 0) {
                count++;
            }
        }
        System.out.print("Count: " + count);
        scanner.close();
    }
}