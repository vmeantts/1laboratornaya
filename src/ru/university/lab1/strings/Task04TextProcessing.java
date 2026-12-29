package ru.university.lab1.strings;

public class Task04TextProcessing {

    public void run() {
        System.out.println("=== Задание 4: Обработка текста ===");
        demonstratePalindrome();
        demonstrateReverseWords();
        demonstrateCharacterStats();
        demonstrateCaesarCipher();
        demonstrateLongestWord();
    }

    private void demonstratePalindrome() {
        System.out.println("\n1. Проверка палиндрома:");
        String text = "А роза упала на лапу Азора!";
        System.out.println("\"" + text + "\" -> " + isPalindrome(text));
    }

    private boolean isPalindrome(String input) {
        if (input == null) {
            return false;
        }
        char[] chars = input.toCharArray();
        int left = 0;
        int right = chars.length - 1;
        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(chars[left])) {
                left++;
            }
            while (left < right && !Character.isLetterOrDigit(chars[right])) {
                right--;
            }
            if (Character.toLowerCase(chars[left]) != Character.toLowerCase(chars[right])) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    private void demonstrateReverseWords() {
        System.out.println("\n2. Разворот порядка слов:");
        String sentence = "кот съел мышь";
        System.out.println("\"" + sentence + "\" -> \"" + reverseWords(sentence) + "\"");
    }

    private String reverseWords(String sentence) {
        if (sentence == null || sentence.isEmpty()) {
            return sentence;
        }
        String[] words = sentence.trim().split("\\s+");
        StringBuilder result = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            result.append(words[i]);
            if (i > 0) {
                result.append(' ');
            }
        }
        return result.toString();
    }

    private void demonstrateCharacterStats() {
        System.out.println("\n3. Подсчёт гласных, согласных, цифр и пробелов за один проход:");
        String sample = "Java 25 LTS — это мощно!";
        int[] stats = countCharacters(sample);
        System.out.println("Строка: \"" + sample + "\"");
        System.out.println("Гласные: " + stats[0] + ", Согласные: " + stats[1]
                + ", Цифры: " + stats[2] + ", Пробелы: " + stats[3]);
    }

    private int[] countCharacters(String text) {
        int vowels = 0, consonants = 0, digits = 0, spaces = 0;
        String allVowels = "aeiouyаеёиоуыэюя";
        char[] chars = text.toCharArray();

        for (char c : chars) {
            if (c == ' ') {
                spaces++;
            } else if (Character.isDigit(c)) {
                digits++;
            } else if (Character.isLetter(c)) {
                char lower = Character.toLowerCase(c);
                if (allVowels.indexOf(lower) >= 0) {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }
        return new int[]{vowels, consonants, digits, spaces};
    }

    private void demonstrateCaesarCipher() {
        System.out.println("\n4. Шифр Цезаря (латиница, с сохранением регистра):");
        String original = "Hello, World! Zzz -> Aaa";
        int shift = 3;
        String encrypted = encryptCaesar(original, shift);
        String decrypted = decryptCaesar(encrypted, shift);
        System.out.println("Исходный текст:  " + original);
        System.out.println("Зашифрованный:   " + encrypted);
        System.out.println("Расшифрованный:  " + decrypted);
    }

    private String encryptCaesar(String text, int shift) {
        char[] chars = text.toCharArray();
        int normalizedShift = ((shift % 26) + 26) % 26;
        for (int i = 0; i < chars.length; i++) {
            char c = chars[i];
            if (c >= 'A' && c <= 'Z') {
                chars[i] = (char) ('A' + (c - 'A' + normalizedShift) % 26);
            } else if (c >= 'a' && c <= 'z') {
                chars[i] = (char) ('a' + (c - 'a' + normalizedShift) % 26);
            }
        }
        return new String(chars);
    }

    private String decryptCaesar(String text, int shift) {
        return encryptCaesar(text, -shift);
    }

    private void demonstrateLongestWord() {
        System.out.println("\n5. Поиск самого длинного слова в строке:");
        String text = "Программирование на языке Java развивает алгоритмическое мышление.";
        System.out.println("Строка: \"" + text + "\"");
        System.out.println("Самое длинное слово: \"" + findLongestWord(text) + "\"");
    }

    private String findLongestWord(String text) {
        if (text == null || text.isEmpty()) {
            return "";
        }
        char[] chars = text.toCharArray();
        int maxStart = 0, maxLen = 0;
        int curStart = 0, curLen = 0;

        for (int i = 0; i <= chars.length; i++) {
            if (i < chars.length && Character.isLetter(chars[i])) {
                if (curLen == 0) {
                    curStart = i;
                }
                curLen++;
            } else {
                if (curLen > maxLen) {
                    maxLen = curLen;
                    maxStart = curStart;
                }
                curLen = 0;
            }
        }
        return new String(chars, maxStart, maxLen);
    }
}
