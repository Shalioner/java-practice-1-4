package ru.mirea;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ===== ЧАСТЬ 1: ПР №8 (Рекурсия, 3 задания: 10, 14, 15) =====
        System.out.println("=== Часть 1. Рекурсия ===");

        // Задание 14: Цифры числа слева направо
        System.out.print("Задание 14 (число 12345 слева направо): ");
        printLeftToRight(12345);
        System.out.println();

        // Задание 15: Цифры числа справа налево
        System.out.print("Задание 15 (число 12345 справа налево): ");
        printRightToLeft(12345);
        System.out.println();

        // Задание 10: Разворот числа без циклов и строк
        System.out.println("Задание 10 (разворот 12345): " + reverseNumber(12345, 0));

        // ===== ЧАСТЬ 2: ПР №18 (Исключения, задания 1-8) =====
        System.out.println();
        System.out.println("=== Часть 2. Исключения ===");

        // Задание 1
        System.out.println("Задание 1:");
        Exception1 ex1 = new Exception1();
        ex1.exceptionDemo();

        // Задания 2, 3, 4 (try-catch + общий Exception + finally)
        System.out.println();
        System.out.println("Задания 2-4:");
        Exception2 ex2 = new Exception2();
        ex2.exceptionDemo(sc);

        // Задания 5 и 6 (throw NullPointerException и перехват в printMessage)
        System.out.println();
        System.out.println("Задания 5-6:");
        ThrowsDemo1 td1 = new ThrowsDemo1();
        td1.printMessage("admin");
        td1.printMessage(null);

        // Задания 7 и 8 (проброс throws Exception и повторный ввод в цикле)
        System.out.println();
        System.out.println("Задания 7-8:");
        ThrowsDemo2 td2 = new ThrowsDemo2();
        td2.getKey(sc);
    }

    // Задание 14 (ПР8)
    static void printLeftToRight(int n) {
        if (n >= 10) {
            printLeftToRight(n / 10);
        }
        System.out.print((n % 10) + " ");
    }

    // Задание 15 (ПР8)
    static void printRightToLeft(int n) {
        System.out.print((n % 10) + " ");
        if (n >= 10) {
            printRightToLeft(n / 10);
        }
    }

    // Задание 10 (ПР8)
    static int reverseNumber(int n, int res) {
        if (n == 0) {
            return res;
        }
        return reverseNumber(n / 10, res * 10 + n % 10);
    }
}

// Задание 1 (ПР18)
class Exception1 {
    public void exceptionDemo() {
        System.out.println("2.0 / 0.0 = " + (2.0 / 0.0));
        try {
            System.out.println(2 / 0);
        } catch (ArithmeticException e) {
            System.out.println("Attempted division by zero");
        }
    }
}

// Задания 2, 3, 4 (ПР18)
class Exception2 {
    public void exceptionDemo(Scanner sc) {
        System.out.print("Enter an integer: ");
        String s = sc.next();
        try {
            int i = Integer.parseInt(s);
            System.out.println("2 / " + i + " = " + (2 / i));
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: введено не целое число");
        } catch (ArithmeticException e) {
            System.out.println("Ошибка: деление на ноль");
        } catch (Exception e) {
            System.out.println("Общее исключение: " + e.getMessage());
        } finally {
            System.out.println("Блок finally выполнен");
        }
    }
}

// Задания 5 и 6 (ПР18)
class ThrowsDemo1 {
    public void printMessage(String key) {
        try {
            String message = getDetails(key);
            System.out.println(message);
        } catch (NullPointerException e) {
            System.out.println("Поймано исключение: " + e.getMessage());
        }
    }

    public String getDetails(String key) {
        if (key == null) {
            throw new NullPointerException("null key in getDetails");
        }
        return "data for " + key;
    }
}

// Задания 7 и 8 (ПР18)
class ThrowsDemo2 {
    public void getKey(Scanner sc) {
        sc.nextLine(); // очистка перевода строки
        while (true) {
            System.out.print("Введите ключ (пустая строка вызовет ошибку): ");
            String key = sc.nextLine();
            try {
                printDetails(key);
                break;
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage() + ". Попробуйте снова.");
            }
        }
    }

    public void printDetails(String key) throws Exception {
        String message = getDetails(key);
        System.out.println(message);
    }

    private String getDetails(String key) throws Exception {
        if (key.equals("")) {
            throw new Exception("Key set to empty string");
        }
        return "data for " + key;
    }
}
