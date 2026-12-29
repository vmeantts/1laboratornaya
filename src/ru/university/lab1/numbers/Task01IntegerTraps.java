package ru.university.lab1.numbers;

public class Task01IntegerTraps {

    public void run() {
        System.out.println("=== Задание 1: Целочисленные ловушки ===");
        printMinMaxValues();
        demonstrateMaxIntOverflow();
        demonstrateMultiplicationOverflow();
        demonstrateDivisionAndModulo();
        demonstrateNarrowingConversion();
        demonstrateCharArithmetic();
        demonstrateSafeAddCheck();
    }

    private void printMinMaxValues() {
        System.out.println("\n1. Границы целочисленных типов:");
        System.out.println("byte:  " + Byte.MIN_VALUE + " .. " + Byte.MAX_VALUE);
        System.out.println("short: " + Short.MIN_VALUE + " .. " + Short.MAX_VALUE);
        System.out.println("int:   " + Integer.MIN_VALUE + " .. " + Integer.MAX_VALUE);
        System.out.println("long:  " + Long.MIN_VALUE + " .. " + Long.MAX_VALUE);
        // Диапазоны определяются количеством бит (8, 16, 32, 64) и использованием
        // дополнительного кода (two's complement), где один старший бит отводится под знак.
    }

    private void demonstrateMaxIntOverflow() {
        System.out.println("\n2. Переполнение Integer.MAX_VALUE + 1:");
        int max = Integer.MAX_VALUE;
        int overflow = max + 1;
        System.out.println("Integer.MAX_VALUE + 1 = " + overflow);
        // В дополнительном коде 0111...1111 (MAX_VALUE) + 1 превращается в 1000...0000,
        // что соответствует минимальному отрицательному значению Integer.MIN_VALUE (-2147483648).
    }

    private void demonstrateMultiplicationOverflow() {
        System.out.println("\n3. Умножение Integer.MAX_VALUE * 2 в int и long:");
        int intRes = Integer.MAX_VALUE * 2;
        long longRes = (long) Integer.MAX_VALUE * 2;
        System.out.println("В int:  " + intRes);
        System.out.println("В long: " + longRes);
        // В первом случае оба операнда имеют тип int, поэтому умножение происходит в 32 битах
        // с переполнением и отбрасыванием старшего бита (результат -2). Во втором случае первый
        // операнд приведён к long (64 бита), поэтому второй автоматически расширяется до long,
        // и переполнения не происходит.
    }

    private void demonstrateDivisionAndModulo() {
        System.out.println("\n4. Деление и остаток для отрицательных чисел:");
        System.out.println("5 / 2   = " + (5 / 2));
        System.out.println("-5 / 2  = " + (-5 / 2));
        System.out.println("5 % 2   = " + (5 % 2));
        System.out.println("-5 % 2  = " + (-5 % 2));
        // Целочисленное деление отбрасывает дробную часть (округление к нулю).
        // В Java знак остатка (%) всегда совпадает со знаком делимого (левого операнда),
        // чтобы выполнялось тождество: (a / b) * b + (a % b) == a -> (-2) * 2 + (-1) == -5.
    }

    private void demonstrateNarrowingConversion() {
        System.out.println("\n5. Сужающее приведение long -> int:");
        long bigValue = (long) Integer.MAX_VALUE + 10L;
        int narrowed = (int) bigValue;
        System.out.println("long: " + bigValue + " -> int: " + narrowed);
        // При явном приведении long (64 бита) к int (32 бита) старшие 32 бита просто отбрасываются.
        // Оставшиеся младшие 32 бита интерпретируются как знаковый int.
    }

    private void demonstrateCharArithmetic() {
        System.out.println("\n6. Арифметика над char:");
        char letter = 'A';
        char nextLetter = (char) (letter + 1);
        char c1 = '1';
        char c2 = '2';
        int sumAsInt = c1 + c2;
        char sumAsChar = (char) (c1 + c2);
        System.out.println("Следующая после 'A': " + nextLetter);
        System.out.println("'1' + '2' как число:  " + sumAsInt + " (коды ASCII 49 + 50)");
        System.out.println("'1' + '2' как символ: " + sumAsChar + " (символ с кодом 99)");
        // char в Java — это 16-битный беззнаковый целочисленный тип (коды UTF-16).
        // При арифметических операциях char автоматически расширяется до int.
    }

    private void demonstrateSafeAddCheck() {
        System.out.println("\n7. Проверка переполнения при сложении int:");
        int a1 = 1_500_000_000, b1 = 1_000_000_000;
        int a2 = 500, b2 = 700;
        System.out.println(a1 + " + " + b1 + " -> переполнение? " + isAddOverflow(a1, b1));
        System.out.println(a2 + " + " + b2 + " -> переполнение? " + isAddOverflow(a2, b2));
    }

    private boolean isAddOverflow(int a, int b) {
        int sum = a + b;
        // Переполнение происходит тогда и только тогда, когда оба слагаемых имеют одинаковый знак,
        // а знак суммы отличается от знака слагаемых.
        return ((a ^ sum) & (b ^ sum)) < 0;
    }
}
