package ru.mirea;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Student {
    private String name;
    private int id;
    private double gpa;
    private Date birthDate;

    public Student(String name, int id, double gpa, Date birthDate) {
        this.name = name;
        this.id = id;
        this.gpa = gpa;
        this.birthDate = birthDate;
    }

    public String getName() { return name; }
    public int getId() { return id; }
    public double getGpa() { return gpa; }
    public Date getBirthDate() { return birthDate; }

    public String getBirthDateString(String format) {
        SimpleDateFormat sdf;
        if (format.equals("short")) {
            sdf = new SimpleDateFormat("dd.MM.yy");
        } else if (format.equals("medium")) {
            sdf = new SimpleDateFormat("dd.MM.yyyy");
        } else {
            sdf = new SimpleDateFormat("dd MMMM yyyy");
        }
        return sdf.format(birthDate);
    }

    public String toString(String format) {
        return name + " (id=" + id + ", gpa=" + gpa + "), дата рождения: " + getBirthDateString(format);
    }

    @Override
    public String toString() {
        return name + " (id=" + id + ", gpa=" + gpa + "), дата рождения: " + getBirthDateString("medium");
    }
}
