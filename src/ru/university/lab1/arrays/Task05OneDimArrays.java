package ru.university.lab1.arrays;

import java.util.Arrays;
import java.util.Random;

public class Task05OneDimArrays {

    public void run() {
        System.out.println("=== Задание 5: Одномерные массивы ===");
        int[] numbers = createRandomArray(10);
        printMinMaxAverage(numbers);
        sortAndPrint(numbers);
        compareArrays();
    }

    private int[] createRandomArray(int size) {
        System.out.println("\n1. Генерация случайного массива размера " + size + ":");
        Random random = new Random();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(100) - 20; // числа от -20 до 79
        }
        System.out.println("Сгенерированный массив: " + arrayToString(arr));
        return arr;
    }

    private void printMinMaxAverage(int[] array) {
        System.out.println("\n2. Поиск минимума, максимума и среднего арифметического:");
        if (array == null || array.length == 0) {
            System.out.println("Массив пуст.");
            return;
        }
        int min = array[0];
        int max = array[0];
        long sum = 0;

        for (int value : array) {
            if (value < min) {
                min = value;
            }
            if (value > max) {
                max = value;
            }
            sum += value;
        }
        double avg = (double) sum / array.length;
        System.out.printf("Min = %d, Max = %d, Average = %.2f%n", min, max, avg);
    }

    private void sortAndPrint(int[] array) {
        System.out.println("\n3. Сортировка массива (выбран алгоритм сортировки вставками / Insertion Sort):");
        int[] copy = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            copy[i] = array[i];
        }
        System.out.println("До сортировки:    " + arrayToString(copy));

        // Сортировка вставками (Insertion Sort): на каждом шаге текущий элемент вставляется
        // на правильную позицию в уже отсортированную левую часть массива.
        for (int i = 1; i < copy.length; i++) {
            int key = copy[i];
            int j = i - 1;
            while (j >= 0 && copy[j] > key) {
                copy[j + 1] = copy[j];
                j--;
            }
            copy[j + 1] = key;
        }

        System.out.println("После сортировки: " + arrayToString(copy));
    }

    private void compareArrays() {
        System.out.println("\n4. Сравнение массивов: ==, .equals() и Arrays.equals():");
        int[] arr1 = {1, 2, 3};
        int[] arr2 = {1, 2, 3};
        int[] arr3 = arr1;

        System.out.println("arr1 == arr2:            " + (arr1 == arr2));
        System.out.println("arr1 == arr3:            " + (arr1 == arr3));
        System.out.println("arr1.equals(arr2):       " + arr1.equals(arr2));
        System.out.println("Arrays.equals(arr1,arr2): " + Arrays.equals(arr1, arr2));
        // Оператор == сравнивает ссылки на объекты в памяти (arr1 и arr2 — разные объекты).
        // Метод arr1.equals(arr2) у массивов не переопределён и наследуется от Object,
        // поэтому работает точно так же, как == (сравнивает ссылки).
        // Arrays.equals(arr1, arr2) поэлементно сравнивает содержимое двух массивов.
    }

    private String arrayToString(int[] array) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < array.length; i++) {
            sb.append(array[i]);
            if (i < array.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
