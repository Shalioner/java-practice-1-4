package ru.mirea;

import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        // Задание 1: сортировка массива Student по iDNumber вставками
        System.out.println("=== Задание 1 (Insertion Sort по iDNumber) ===");
        Student[] group1 = {
            new Student("Иванов", 105, 4.2),
            new Student("Петров", 101, 4.8),
            new Student("Сидоров", 104, 3.6),
            new Student("Смирнов", 102, 4.5),
            new Student("Кузнецов", 103, 3.9)
        };
        insertionSort(group1);
        for (int i = 0; i < group1.length; i++) {
            System.out.println(group1[i]);
        }

        // Задание 2: быстрая сортировка по GPA (убывание) через Comparator
        System.out.println();
        System.out.println("=== Задание 2 (Quick Sort по GPA, убывание) ===");
        SortingStudentsByGPA comp = new SortingStudentsByGPA();
        quickSort(group1, 0, group1.length - 1, comp);
        for (int i = 0; i < group1.length; i++) {
            System.out.println(group1[i]);
        }

        // Задание 3: объединение двух списков студентов сортировкой слиянием
        System.out.println();
        System.out.println("=== Задание 3 (Merge Sort двух списков по iDNumber) ===");
        Student[] listA = {
            new Student("Морозов", 108, 4.1),
            new Student("Волков", 102, 3.8),
            new Student("Соколов", 106, 4.7)
        };
        Student[] listB = {
            new Student("Попов", 109, 4.0),
            new Student("Лебедев", 101, 4.9),
            new Student("Новиков", 104, 3.5)
        };
        Student[] all = new Student[listA.length + listB.length];
        for (int i = 0; i < listA.length; i++) all[i] = listA[i];
        for (int i = 0; i < listB.length; i++) all[listA.length + i] = listB[i];

        mergeSort(all, 0, all.length - 1);
        for (int i = 0; i < all.length; i++) {
            System.out.println(all[i]);
        }

        // Задание 4: полиморфная сортировка через Comparable (selectionSort)
        System.out.println();
        System.out.println("=== Задание 4 (Своя реализация Comparable) ===");
        Student[] group4 = {
            new Student("Орлов", 30, 4.1),
            new Student("Зайцев", 10, 4.6),
            new Student("Павлов", 20, 3.7)
        };
        selectionSort(group4);
        for (int i = 0; i < group4.length; i++) {
            System.out.println(group4[i]);
        }
    }

    // Сортировка вставками по iDNumber
    static void insertionSort(Student[] arr) {
        for (int i = 1; i < arr.length; i++) {
            Student key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j].getIDNumber() > key.getIDNumber()) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    // Быстрая сортировка с Comparator
    static void quickSort(Student[] arr, int left, int right, Comparator<Student> comp) {
        if (left >= right) return;
        int i = left;
        int j = right;
        Student pivot = arr[(left + right) / 2];
        while (i <= j) {
            while (comp.compare(arr[i], pivot) < 0) i++;
            while (comp.compare(arr[j], pivot) > 0) j--;
            if (i <= j) {
                Student tmp = arr[i];
                arr[i] = arr[j];
                arr[j] = tmp;
                i++;
                j--;
            }
        }
        if (left < j) quickSort(arr, left, j, comp);
        if (i < right) quickSort(arr, i, right, comp);
    }

    // Сортировка слиянием
    static void mergeSort(Student[] arr, int left, int right) {
        if (left >= right) return;
        int mid = (left + right) / 2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }

    static void merge(Student[] arr, int left, int mid, int right) {
        Student[] tmp = new Student[right - left + 1];
        int i = left;
        int j = mid + 1;
        int k = 0;
        while (i <= mid && j <= right) {
            if (arr[i].compareTo(arr[j]) <= 0) {
                tmp[k++] = arr[i++];
            } else {
                tmp[k++] = arr[j++];
            }
        }
        while (i <= mid) tmp[k++] = arr[i++];
        while (j <= right) tmp[k++] = arr[j++];
        for (int t = 0; t < tmp.length; t++) {
            arr[left + t] = tmp[t];
        }
    }

    // Обобщённая сортировка выбором для любых Comparable
    @SuppressWarnings({"rawtypes", "unchecked"})
    static void selectionSort(Comparable[] list) {
        for (int i = 0; i < list.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < list.length; j++) {
                if (list[j].compareTo(list[min]) < 0) {
                    min = j;
                }
            }
            Comparable tmp = list[min];
            list[min] = list[i];
            list[i] = tmp;
        }
    }
}

class Student implements Comparable<Student> {
    private String name;
    private int iDNumber;
    private double gpa;

    public Student(String name, int iDNumber, double gpa) {
        this.name = name;
        this.iDNumber = iDNumber;
        this.gpa = gpa;
    }

    public String getName() { return name; }
    public int getIDNumber() { return iDNumber; }
    public double getGpa() { return gpa; }

    @Override
    public int compareTo(Student other) {
        return this.iDNumber - other.iDNumber;
    }

    @Override
    public String toString() {
        return name + " (id=" + iDNumber + ", gpa=" + gpa + ")";
    }
}

class SortingStudentsByGPA implements Comparator<Student> {
    @Override
    public int compare(Student a, Student b) {
        if (a.getGpa() < b.getGpa()) return 1;
        if (a.getGpa() > b.getGpa()) return -1;
        return 0;
    }
}
