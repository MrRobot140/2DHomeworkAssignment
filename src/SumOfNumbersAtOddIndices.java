public class SumOfNumbersAtOddIndices {
    public static void main(String[] args) {
        int[] numbers = {2, 7, 9, 2, 41, 67, 1, 6};
        int sum = 0;

        for (int i = 1; i < numbers.length; i += 2) {
            sum += numbers[i];
        }
        System.out.print("Sum: " + sum);
    }
}