package ru.university.lab1.util;

import java.util.Arrays;

public class Task07Methods {

    public void run() {
        System.out.println("=== Задание 7: Методы и передача аргументов ===");
        demonstrateOverloading();
        demonstrateVarargs();
        demonstratePowerImplementations();
    }

    private void demonstrateOverloading() {
        System.out.println("\n1. Перегрузка метода print:");
        print(42);
        print(3.1415);
        print("Привет, Java 25!");
        print(new int[]{10, 20, 30});
    }

    private void print(int value) {
        System.out.println("Вызван print(int): " + value);
    }

    private void print(double value) {
        System.out.println("Вызван print(double): " + value);
    }

    private void print(String value) {
        System.out.println("Вызван print(String): " + value);
    }

    private void print(int[] values) {
        System.out.println("Вызван print(int[]): " + Arrays.toString(values));
    }

    private void demonstrateVarargs() {
        System.out.println("\n2. Метод с varargs (сумма произвольного числа аргументов):");
        System.out.println("sum() без аргументов:     " + sum());
        System.out.println("sum(1, 2, 3, 4, 5):       " + sum(1, 2, 3, 4, 5));
        int[] arr = {10, 20, 30};
        System.out.println("sum(new int[]{10,20,30}): " + sum(arr));
    }

    private int sum(int... numbers) {
        int total = 0;
        for (int n : numbers) {
            total += n;
        }
        return total;
    }

    private void demonstratePowerImplementations() {
        System.out.println("\n3. Возведение в степень (рекурсия vs итерация vs Math.pow):");
        double[] bases = {2.0, 3.0, 5.0};
        int[] exponents = {0, 1, 5};

        for (double base : bases) {
            for (int exp : exponents) {
                double rec = powerRecursive(base, exp);
                double iter = powerIterative(base, exp);
                double std = Math.pow(base, exp);
                System.out.printf("%.1f^%d -> recursive=%.1f, iterative=%.1f, Math.pow=%.1f%n",
                        base, exp, rec, iter, std);
            }
        }
        /*
         * Сравнение производительности (гипотеза):
         * Итеративная реализация (powerIterative) будет работать быстрее рекурсивной (powerRecursive).
         * Причина: при каждом рекурсивном вызове в стеке вызовов (Call Stack) выделяется новый
         * стековый фрейм (stack frame), сохраняются локальные переменные, параметры и адрес возврата,
         * после чего выполняется переход и возврат управления. В цикле же все вычисления происходят
         * внутри одного стекового фрейма с простым обновлением переменных в регистрах/памяти без
         * накладных расходов на вызовы методов (и без риска StackOverflowError при больших степенях).
         */
    }

    private double powerRecursive(double base, int exp) {
        if (exp == 0) {
            return 1.0;
        }
        if (exp == 1) {
            return base;
        }
        return base * powerRecursive(base, exp - 1);
    }

    private double powerIterative(double base, int exp) {
        double result = 1.0;
        for (int i = 0; i < exp; i++) {
            result *= base;
        }
        return result;
    }
}
