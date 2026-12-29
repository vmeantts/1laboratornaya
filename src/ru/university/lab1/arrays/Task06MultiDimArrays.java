package ru.university.lab1.arrays;

import java.util.Random;

public class Task06MultiDimArrays {

    public void run() {
        System.out.println("=== Задание 6: Многомерные массивы ===");
        int[][] matrixA = createAndPrintMatrix(2, 3, "Матрица A (2x3)");
        demonstrateTranspose(matrixA);
        demonstrateMultiplication(matrixA);
    }

    private int[][] createAndPrintMatrix(int rows, int cols, String title) {
        System.out.println("\n1. Создание и вывод: " + title);
        int[][] matrix = generateMatrix(rows, cols);
        printMatrix(matrix);
        return matrix;
    }

    private void demonstrateTranspose(int[][] matrix) {
        System.out.println("\n2. Транспонирование матрицы:");
        int[][] transposed = transposeMatrix(matrix);
        printMatrix(transposed);
    }

    private void demonstrateMultiplication(int[][] matrixA) {
        System.out.println("\n3. Умножение матриц:");
        int[][] matrixB = generateMatrix(3, 2);
        System.out.println("Матрица B (3x2):");
        printMatrix(matrixB);

        System.out.println("Результат A * B (2x2):");
        int[][] product = multiplyMatrices(matrixA, matrixB);
        if (product != null) {
            printMatrix(product);
        }

        System.out.println("Попытка умножения несогласованных матриц A (2x3) * A (2x3):");
        multiplyMatrices(matrixA, matrixA);
    }

    private int[][] generateMatrix(int rows, int cols) {
        Random random = new Random();
        int[][] matrix = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = random.nextInt(10);
            }
        }
        return matrix;
    }

    private int[][] transposeMatrix(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] result = new int[cols][rows];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[j][i] = matrix[i][j];
            }
        }
        return result;
    }

    private int[][] multiplyMatrices(int[][] a, int[][] b) {
        if (a == null || b == null || a.length == 0 || b.length == 0 || a[0].length != b.length) {
            System.out.println("Ошибка: размеры матриц не согласованы для умножения "
                    + "(число столбцов первой должно равняться числу строк второй).");
            return null;
        }
        int rowsA = a.length;
        int colsA = a[0].length;
        int colsB = b[0].length;
        int[][] result = new int[rowsA][colsB];

        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                for (int k = 0; k < colsA; k++) {
                    result[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        return result;
    }

    private void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.printf("%4d", val);
            }
            System.out.println();
        }
    }
}
