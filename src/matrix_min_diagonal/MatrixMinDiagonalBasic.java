package matrix_min_diagonal;

public class MatrixMinDiagonalBasic {
    public static void main(String[] args) {
        int[][] example1 = {
                {1, 2, 3, 4, 5},
                {5, 7, 9, 2, 1},
                {0, 9, 1, 8, 7},
                {6, 3, 6, 6, 6},
                {99, 100, -2, 3, 1}
        };

        int[][] example2 = {
                {1, 2, 3, 4},
                {5, 7, 9, 2},
                {0, 9, 1, 8},
                {6, 3, 6, 6}
        };

        int[][] example3 = {
                {1, 8, 2, 2, 13},
                {6, 7, 33, 1, 12},
                {3, 2, 24, 5, -2},
                {75, 68, 9, 5, 0},
                {2, 88, 55, -5, 56}
        };

        System.out.println(findMinInMatrix(example3));
    }

    private static int findMinInMatrix(int[][] matrix) {
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < matrix.length; i++) {
            int j = matrix[0].length - 1 - i;
            int currentValue = matrix[i][j];
            if (i != j) {
                min = (currentValue > min) ? min : currentValue;
            }
        }
        return min;
    }
}
