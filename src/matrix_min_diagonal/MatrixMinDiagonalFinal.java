package matrix_min_diagonal;

public class MatrixMinDiagonalFinal {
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

    public static int findMinInMatrix(int[][] matrix) {
        int n = matrix.length;
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            if ((n % 2 != 0) && (i == n / 2)) {
                continue;
            }

            int val = matrix[i][n - 1 - i];
            if (val < min) {
                min = val;
            }
        }

        return min;
    }
}
