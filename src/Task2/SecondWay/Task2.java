package Task2.SecondWay;

public class Task2 {
    public static void main(String[] args) {
        int[][] matrixFive = {
                {1, 2, 3, 4, 5},
                {5, 7, 9, 2, 1},
                {0, 9, 1, 8, 7},
                {6, 3, 6, 6, 6},
                {99, 100, -2, 3, 1}
        };

        int[][] matrixFour = {
                {1, 2, 3, 4},
                {5, 7, 9, 2},
                {0, 9, 1, 8},
                {6, 3, 6, 6},
                {6, 3, 6, 6},
                {6, 3, 6, 6}
        };

        System.out.println(findMinInMatrix(matrixFour));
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
