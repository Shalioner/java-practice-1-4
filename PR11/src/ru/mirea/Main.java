package ru.mirea;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        // Задание 1
        System.out.println("Задание 1");
        String surname = "Шульгин";

        Calendar cal1 = Calendar.getInstance();
        cal1.set(2026, Calendar.NOVEMBER, 20, 10, 30, 0);
        Date d1 = cal1.getTime();
        Date d2 = new Date();

        SimpleDateFormat sdf1 = new SimpleDateFormat("dd.MM.yyyy HH:mm:ss");
        System.out.println("Разработчик: " + surname);
        System.out.println("Получено: " + sdf1.format(d1));
        System.out.println("Сдано: " + sdf1.format(d2));

        // Задание 2
        System.out.println();
        System.out.println("Задание 2");
        SimpleDateFormat sdf2 = new SimpleDateFormat("dd.MM.yyyy HH:mm");
        Date now = new Date();
        System.out.println("Сейчас: " + sdf2.format(now));
        System.out.println("Введите дату (дд.мм.гггг чч:мм):");
        String str = scan.nextLine();

        try {
            Date userDate = sdf2.parse(str);
            if (userDate.before(now)) {
                System.out.println("Эта дата раньше текущей");
            } else if (userDate.after(now)) {
                System.out.println("Эта дата позже текущей");
            } else {
                System.out.println("Даты равны");
            }
        } catch (Exception e) {
            System.out.println("Неверный формат даты");
        }

        // Задание 3
        System.out.println();
        System.out.println("Задание 3");
        Calendar c = Calendar.getInstance();
        c.set(2005, Calendar.MAY, 15);
        Student s = new Student("Петров Иван", 12, 4.3, c.getTime());

        System.out.println(s);
        System.out.println("Короткий: " + s.toString("short"));
        System.out.println("Средний: " + s.toString("medium"));
        System.out.println("Полный: " + s.toString("full"));

        // Задание 4
        System.out.println();
        System.out.println("Задание 4");
        System.out.print("Год: ");
        int y = scan.nextInt();
        System.out.print("Месяц: ");
        int m = scan.nextInt();
        System.out.print("Число: ");
        int d = scan.nextInt();
        System.out.print("Часы: ");
        int h = scan.nextInt();
        System.out.print("Минуты: ");
        int min = scan.nextInt();

        Calendar cal4 = Calendar.getInstance();
        cal4.set(y, m - 1, d, h, min, 0);
        Date date4 = cal4.getTime();

        System.out.println("Date: " + date4);
        System.out.println("Date (формат): " + sdf2.format(date4));
        System.out.println("Calendar: " + cal4.get(Calendar.DAY_OF_MONTH) + "." + (cal4.get(Calendar.MONTH) + 1) + "." + cal4.get(Calendar.YEAR) + " " + cal4.get(Calendar.HOUR_OF_DAY) + ":" + cal4.get(Calendar.MINUTE));

        // Задание 5
        System.out.println();
        System.out.println("Задание 5");
        ArrayList<Integer> arr = new ArrayList<>();
        LinkedList<Integer> list = new LinkedList<>();

        int n = 100000;
        long t1, t2;

        t1 = System.nanoTime();
        for (int i = 0; i < n; i++) {
            arr.add(i);
        }
        t2 = System.nanoTime();
        System.out.println("Добавление ArrayList: " + (t2 - t1) / 1000000.0 + " мс");

        t1 = System.nanoTime();
        for (int i = 0; i < n; i++) {
            list.add(i);
        }
        t2 = System.nanoTime();
        System.out.println("Добавление LinkedList: " + (t2 - t1) / 1000000.0 + " мс");

        t1 = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            arr.add(arr.size() / 2, i);
        }
        t2 = System.nanoTime();
        System.out.println("Вставка в середину ArrayList: " + (t2 - t1) / 1000000.0 + " мс");

        t1 = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            list.add(list.size() / 2, i);
        }
        t2 = System.nanoTime();
        System.out.println("Вставка в середину LinkedList: " + (t2 - t1) / 1000000.0 + " мс");

        t1 = System.nanoTime();
        arr.contains(99999);
        t2 = System.nanoTime();
        System.out.println("Поиск ArrayList: " + (t2 - t1) / 1000000.0 + " мс");

        t1 = System.nanoTime();
        list.contains(99999);
        t2 = System.nanoTime();
        System.out.println("Поиск LinkedList: " + (t2 - t1) / 1000000.0 + " мс");

        t1 = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            arr.remove(0);
        }
        t2 = System.nanoTime();
        System.out.println("Удаление из начала ArrayList: " + (t2 - t1) / 1000000.0 + " мс");

        t1 = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            list.remove(0);
        }
        t2 = System.nanoTime();
        System.out.println("Удаление из начала LinkedList: " + (t2 - t1) / 1000000.0 + " мс");
    }
}
