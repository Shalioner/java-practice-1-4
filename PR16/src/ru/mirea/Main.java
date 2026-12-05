package ru.mirea;

import java.io.*;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // ===== ЧАСТЬ 1: КОЛЛЕКЦИИ =====
        System.out.println("=== 1. Тест ArrayList ===");
        ArrayList<String> arr = new ArrayList<>();
        arr.add("Россия");
        arr.add("Китай");
        arr.add("Франция");
        arr.add(1, "Италия");
        System.out.println("Элемент с индексом 1: " + arr.get(1));
        arr.set(1, "Испания");
        System.out.println("Размер: " + arr.size());
        System.out.println("Есть Россия? " + arr.contains("Россия"));
        arr.remove("Франция");
        System.out.println("ArrayList: " + arr);

        System.out.println();
        System.out.println("=== 2. Тест LinkedList ===");
        LinkedList<String> list = new LinkedList<>();
        list.add("Москва");
        list.addFirst("Казань");
        list.addLast("Сочи");
        System.out.println("Первый: " + list.getFirst() + ", последний: " + list.getLast());
        list.removeFirst();
        System.out.println("LinkedList после removeFirst: " + list);

        System.out.println();
        System.out.println("=== 3. Своя коллекция MyArrayList ===");
        MyArrayList<String> my = new MyArrayList<>();
        my.add("Java");
        my.add("OOP");
        my.add("MIREA");
        System.out.println("Размер: " + my.size());
        System.out.println("Элемент 1: " + my.get(1));
        my.remove(1);
        System.out.println("После удаления индекса 1: " + my);

        // ===== ЧАСТЬ 2: ПР №16 (РАБОТА С ФАЙЛАМИ) =====
        System.out.println();
        System.out.println("=== Работа с файлами (ПР №16) ===");
        Scanner sc = new Scanner(System.in);
        String fileName = "notes.txt";

        // 1. Запись в файл
        System.out.print("1) Введите текст для записи в файл: ");
        String text1 = sc.nextLine();
        writeFile(fileName, text1, false);

        // 2. Вывод из файла
        System.out.println("2) Содержимое файла:");
        readFile(fileName);

        // 3. Замена информации в файле
        System.out.print("3) Введите новый текст (замена файла): ");
        String text2 = sc.nextLine();
        writeFile(fileName, text2, false);
        System.out.println("После замены:");
        readFile(fileName);

        // 4. Добавление в конец файла
        System.out.print("4) Введите текст для добавления в конец: ");
        String text3 = sc.nextLine();
        writeFile(fileName, "\n" + text3, true);
        System.out.println("Итоговое содержимое файла:");
        readFile(fileName);
    }

    static void writeFile(String path, String text, boolean append) {
        try (FileWriter writer = new FileWriter(path, append)) {
            writer.write(text);
            writer.flush();
        } catch (IOException e) {
            System.out.println("Ошибка записи: " + e.getMessage());
        }
    }

    static void readFile(String path) {
        try (FileReader reader = new FileReader(path)) {
            int c;
            while ((c = reader.read()) != -1) {
                System.out.print((char) c);
            }
            System.out.println();
        } catch (IOException e) {
            System.out.println("Ошибка чтения: " + e.getMessage());
        }
    }
}

class MyArrayList<T> {
    private Object[] data = new Object[4];
    private int size = 0;

    public void add(T item) {
        if (size == data.length) {
            Object[] bigger = new Object[data.length * 2];
            for (int i = 0; i < size; i++) {
                bigger[i] = data[i];
            }
            data = bigger;
        }
        data[size] = item;
        size++;
    }

    @SuppressWarnings("unchecked")
    public T get(int index) {
        return (T) data[index];
    }

    public void remove(int index) {
        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }
        size--;
        data[size] = null;
    }

    public int size() {
        return size;
    }

    @Override
    public String toString() {
        String res = "[";
        for (int i = 0; i < size; i++) {
            res += data[i];
            if (i < size - 1) res += ", ";
        }
        return res + "]";
    }
}
