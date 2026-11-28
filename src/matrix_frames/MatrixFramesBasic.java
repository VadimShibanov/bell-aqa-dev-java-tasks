package matrix_frames;

import java.util.Arrays;
import java.util.Scanner;

public class MatrixFramesBasic {
    public static void main(String[] args) {
        fillingMatrix();
    }

    public static void fillingMatrix() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите количество строк: ");
        int lineAmount = scanner.nextInt();
        System.out.println("Введите количество столбцов: ");
        int columnAmount = scanner.nextInt();

        int[][] matrix = new int[lineAmount][columnAmount];

        int frames = matrix[0].length / 2;
        int initialValue = frames - 1;

        for (int j = 0; j < frames; j++) {
            for (int t = 0; t < matrix.length; t++) {
                if (matrix[j][t] <= initialValue) {
                    matrix[j][t] = initialValue;
                    matrix[matrix.length - 1 - j][t] = initialValue;
                }

                if (matrix[t][j] <= initialValue) {
                    matrix[t][j] = initialValue;
                    matrix[t][matrix[0].length - 1 - j] = initialValue;
                }
            }

            initialValue--;
        }

        System.out.println(Arrays.deepToString(matrix));
    }
}
