public class MaxInEachMatrixRow {
    public static void main(String[] args) {
        int[][] matrix = {
                {2, 8, 3, 1},
                {9, 4, 6, 5},
                {7, 0, 11, 2}
        };

        for (int i = 0; i < matrix.length; i++) {
            int max = matrix[i][0];

            for (int j = 1; j < matrix[i].length; j++) {
                if (matrix[i][j] > max) {
                    max = matrix[i][j];
                }
            }
            System.out.println("Row " + i + ": " + max);
        }
    }
}