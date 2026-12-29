package ru.university.lab1;

import ru.university.lab1.arrays.Task05OneDimArrays;
import ru.university.lab1.arrays.Task06MultiDimArrays;
import ru.university.lab1.numbers.Task01IntegerTraps;
import ru.university.lab1.numbers.Task02FloatingPoint;
import ru.university.lab1.numbers.Task03Bitwise;
import ru.university.lab1.strings.Task04TextProcessing;
import ru.university.lab1.util.Task07Methods;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        new Main().runMenu();
    }

    private void runMenu() {
        Scanner scanner = new Scanner(System.in);
        int choice = -1;

        do {
            printMenu();
            if (!scanner.hasNextInt()) {
                System.out.println("Ошибка ввода: необходимо ввести целое число от 0 до 8.");
                scanner.next(); // очищаем некорректный токен
                continue;
            }
            choice = scanner.nextInt();

            // Switch-выражение со стрелочным синтаксисом (Задание 8)
            boolean shouldContinue = switch (choice) {
                case 1 -> { new Task01IntegerTraps().run(); yield true; }
                case 2 -> { new Task02FloatingPoint().run(); yield true; }
                case 3 -> { new Task03Bitwise().run(); yield true; }
                case 4 -> { new Task04TextProcessing().run(); yield true; }
                case 5 -> { new Task05OneDimArrays().run(); yield true; }
                case 6 -> { new Task06MultiDimArrays().run(); yield true; }
                case 7 -> { new Task07Methods().run(); yield true; }
                case 8 -> { printHelp(); yield true; }
                case 0 -> {
                    System.out.println("Завершение работы программы.");
                    yield false;
                }
                default -> {
                    System.out.println("Неизвестный пункт меню. Выберите число от 0 до 8.");
                    yield true;
                }
            };

            if (!shouldContinue) {
                break;
            }
        } while (true);

        scanner.close();
    }

    private void printMenu() {
        String menuText = """
                
                ================ МЕНЮ ЛАБОРАТОРНОЙ РАБОТЫ №1 ================
                1. Целочисленные ловушки (типы, переполнение, char)
                2. Вещественная арифметика (IEEE 754, epsilon, NaN)
                3. Побитовые операции (сдвиги, биты, XOR-обмен)
                4. Обработка текста (палиндром, слова, шифр Цезаря)
                5. Одномерные массивы (min/max/avg, сортировка, сравнение)
                6. Многомерные массивы (матрицы, транспонирование, умножение)
                7. Методы и передача аргументов (перегрузка, varargs, рекурсия)
                8. Справка о программе
                0. Выход
                =============================================================
                Выберите номер пункта:\s""";
        System.out.print(menuText);
    }

    private void printHelp() {
        String helpText = """
                
                --- СПРАВКА ---
                Лабораторная работа №1: Типы данных, строки и массивы в Java 25.
                Проект собран без использования коллекций, Stream API и исключений.
                Для запуска конкретного модуля введите его номер (1–7) и нажмите Enter.
                Для выхода из программы введите 0.
                ---------------""";
        System.out.println(helpText);
    }
}
