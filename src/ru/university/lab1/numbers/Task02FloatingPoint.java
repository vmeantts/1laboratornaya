package ru.university.lab1.numbers;

public class Task02FloatingPoint {

    public void run() {
        System.out.println("=== Задание 2: Вещественная арифметика ===");
        demonstratePrecisionLoss();
        demonstrateLoopAddition();
        demonstrateEpsilonComparison();
        demonstrateSpecialValues();
        demonstrateRoundingMethods();
        demonstrateFloatVsDouble();
    }

    private void demonstratePrecisionLoss() {
        System.out.println("\n1. 0.1 + 0.2:");
        double res = 0.1 + 0.2;
        System.out.println("0.1 + 0.2 = " + res);
        // В стандарте IEEE 754 числа 0.1 и 0.2 не представимы в виде конечной двоичной дроби
        // (они бесконечны в двоичной системе), поэтому хранятся с минимальной погрешностью округления,
        // которая накапливается при сложении.
    }

    private void demonstrateLoopAddition() {
        System.out.println("\n2. Сложение 0.1 десять раз в цикле:");
        double sum = 0.0;
        for (int i = 0; i < 10; i++) {
            sum += 0.1;
        }
        System.out.println("Сумма = " + sum + ", равна ли 1.0 через == ? " + (sum == 1.0));
        // Из-за накопления погрешности двоичного представления 0.1 итоговая сумма равна
        // 0.9999999999999999, поэтому строгое сравнение == возвращает false.
    }

    private void demonstrateEpsilonComparison() {
        System.out.println("\n3. Сравнение double с заданной точностью (epsilon):");
        double a = 0.1 + 0.2;
        double b = 0.3;
        double eps = 1e-9;
        System.out.println("equalsWithEpsilon(0.1 + 0.2, 0.3, 1e-9) = " + equalsWithEpsilon(a, b, eps));
    }

    private boolean equalsWithEpsilon(double a, double b, double epsilon) {
        return Math.abs(a - b) < epsilon;
    }

    private void demonstrateSpecialValues() {
        System.out.println("\n4. Infinity, -Infinity и NaN:");
        double posInf = 1.0 / 0.0;
        double negInf = -1.0 / 0.0;
        double nan = 0.0 / 0.0;
        System.out.println("1.0 / 0.0  = " + posInf);
        System.out.println("-1.0 / 0.0 = " + negInf);
        System.out.println("0.0 / 0.0  = " + nan);
        System.out.println("NaN == NaN ? " + (nan == nan));
        System.out.println("Double.isNaN(nan) ? " + Double.isNaN(nan));
        // По стандарту IEEE 754 любое сравнение с NaN (включая NaN == NaN) всегда даёт false.
    }

    private void demonstrateRoundingMethods() {
        System.out.println("\n5. Сравнение способов округления для 2.7 и -2.7:");
        double pos = 2.7;
        double neg = -2.7;
        System.out.println("Число 2.7:  (int)=" + (int) pos + ", round=" + Math.round(pos)
                + ", floor=" + Math.floor(pos) + ", ceil=" + Math.ceil(pos));
        System.out.println("Число -2.7: (int)=" + (int) neg + ", round=" + Math.round(neg)
                + ", floor=" + Math.floor(neg) + ", ceil=" + Math.ceil(neg));
        // (int) просто отбрасывает дробную часть; floor округляет вниз (к -Infinity);
        // ceil округляет вверх (к +Infinity); round округляет к ближайшему целому.
    }

    private void demonstrateFloatVsDouble() {
        System.out.println("\n6. Точность float (32 бита) vs double (64 бита):");
        float f = 1.0f / 3.0f;
        double d = 1.0 / 3.0;
        System.out.printf("float  1/3 = %.16f%n", f);
        System.out.printf("double 1/3 = %.16f%n", d);
        // float имеет 23 бита мантиссы (около 6-7 значащих десятичных цифр),
        // тогда как double имеет 52 бита мантиссы (около 15-16 значащих цифр).
    }
}
