package ru.university.lab1.numbers;

public class Task03Bitwise {

    public void run() {
        System.out.println("=== Задание 3: Побитовые операции ===");
        demonstrateBasicOperators();
        demonstrateShiftDifference();
        demonstrateBitwiseHelpers();
        demonstrateXorSwap();
    }

    private void demonstrateBasicOperators() {
        System.out.println("\n1. Операторы &, |, ^, ~, <<, >>, >>>:");
        int a = 12; // 0000 1100
        int b = 10; // 0000 1010
        System.out.println("a = 12 (1100), b = 10 (1010)");
        System.out.println("a & b   = " + (a & b) + " (1000)");
        System.out.println("a | b   = " + (a | b) + " (1110)");
        System.out.println("a ^ b   = " + (a ^ b) + " (0110)");
        System.out.println("~a      = " + (~a));
        System.out.println("a << 1  = " + (a << 1));
        System.out.println("a >> 1  = " + (a >> 1));
        System.out.println("a >>> 1 = " + (a >>> 1));
    }

    private void demonstrateShiftDifference() {
        System.out.println("\n2. Разница между >> и >>> на отрицательном числе:");
        int neg = -16;
        System.out.println("-16 >> 2  = " + (neg >> 2));
        System.out.println("-16 >>> 2 = " + (neg >>> 2));
        // Оператор >> (арифметический сдвиг) сохраняет знаковый бит (слева дописываются единицы
        // для отрицательных чисел), поэтому -16 >> 2 даёт -4.
        // Оператор >>> (логический беззнаковый сдвиг) всегда заполняет освободившиеся слева биты
        // нулями, превращая отрицательное число в большое положительное (1073741820).
    }

    private void demonstrateBitwiseHelpers() {
        System.out.println("\n3. Чётность, степень двойки, подсчёт единичных битов:");
        System.out.println("isEven(7) = " + isEven(7) + ", isEven(8) = " + isEven(8));
        System.out.println("isPowerOfTwo(16) = " + isPowerOfTwo(16) + ", isPowerOfTwo(18) = " + isPowerOfTwo(18));
        System.out.println("countSetBits(29) [11101] = " + countSetBits(29));
    }

    private boolean isEven(int n) {
        return (n & 1) == 0;
    }

    private boolean isPowerOfTwo(int n) {
        // У степени двойки в двоичной записи ровно одна единица: 8 (1000) & 7 (0111) == 0.
        return n > 0 && (n & (n - 1)) == 0;
    }

    private int countSetBits(int n) {
        int count = 0;
        while (n != 0) {
            n &= (n - 1); // Алгоритм Кернигана: сбрасывает младший единичный бит
            count++;
        }
        return count;
    }

    private void demonstrateXorSwap() {
        System.out.println("\n4. Обмен переменных через XOR без временной переменной:");
        int x = 25;
        int y = 42;
        System.out.println("До обмена:    x = " + x + ", y = " + y);
        x = x ^ y;
        y = x ^ y;
        x = x ^ y;
        System.out.println("После обмена: x = " + x + ", y = " + y);
    }
}
