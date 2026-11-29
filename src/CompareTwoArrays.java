public class CompareTwoArrays {
    public static void main(String[] args) {
        int[] first = {1, 2, 3, 4, 5, 6};
        int[] second = {1, 8, 3, 9, 5, 0};
        int count = 0;

        for (int i = 0; i < first.length; i++) {
            if (first[i] == second[i]) {
                count++;
            }
        }
        System.out.print("Matches: " + count);
    }
}