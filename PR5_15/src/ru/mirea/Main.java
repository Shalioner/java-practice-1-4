package ru.mirea;

import java.awt.*;
import java.awt.event.*;
import java.util.Date;
import java.util.Random;
import java.util.Scanner;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1 - Матч (ПР5.1)");
        System.out.println("2 - 20 фигур (ПР5.2)");
        System.out.println("3 - Картинка (ПР5.3)");
        System.out.println("4 - Анимация (ПР5.4)");
        System.out.println("5 - Static, Circle, StopWatch (ч.2)");
        System.out.println("6 - Калькулятор 2 числа (ПР15.1)");
        System.out.println("7 - Страны JComboBox (ПР15.2)");
        System.out.println("8 - Меню и текст (ПР15.3)");
        System.out.println("9 - Калькулятор сетка (ПР15.4)");
        int n = sc.nextInt();

        if (n == 1) task1Match();
        if (n == 2) task2Shapes();
        if (n == 3) task3Image(args);
        if (n == 4) task4Anim();
        if (n == 5) task5Static();
        if (n == 6) task6Calc1();
        if (n == 7) task7Combo();
        if (n == 8) task8Menu();
        if (n == 9) task9CalcGrid();
    }

    // ПР5 задание 1: AC Milan vs Real Madrid
    static int milan = 0;
    static int madrid = 0;

    static void task1Match() {
        JFrame f = new JFrame("Match");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(300, 180);
        f.setLayout(new FlowLayout());

        JButton b1 = new JButton("AC Milan");
        JButton b2 = new JButton("Real Madrid");
        JLabel l1 = new JLabel("Result: 0 X 0");
        JLabel l2 = new JLabel("Last Scorer: N/A");
        JLabel l3 = new JLabel("Winner: DRAW");

        f.add(b1);
        f.add(b2);
        f.add(l1);
        f.add(l2);
        f.add(l3);

        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                milan++;
                l1.setText("Result: " + milan + " X " + madrid);
                l2.setText("Last Scorer: AC Milan");
                if (milan > madrid) l3.setText("Winner: AC Milan");
                else if (madrid > milan) l3.setText("Winner: Real Madrid");
                else l3.setText("Winner: DRAW");
            }
        });

        b2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                madrid++;
                l1.setText("Result: " + milan + " X " + madrid);
                l2.setText("Last Scorer: Real Madrid");
                if (milan > madrid) l3.setText("Winner: AC Milan");
                else if (madrid > milan) l3.setText("Winner: Real Madrid");
                else l3.setText("Winner: DRAW");
            }
        });

        f.setVisible(true);
    }

    // ПР5 задание 2: 20 случайных фигур
    static void task2Shapes() {
        JFrame f = new JFrame("Shapes");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(500, 400);

        Shape[] arr = new Shape[20];
        Random r = new Random();
        for (int i = 0; i < 20; i++) {
            Color c = new Color(r.nextInt(255), r.nextInt(255), r.nextInt(255));
            int x = r.nextInt(400);
            int y = r.nextInt(300);
            if (r.nextInt(2) == 0) {
                arr[i] = new CircleShape(c, x, y, 20 + r.nextInt(40));
            } else {
                arr[i] = new RectShape(c, x, y, 20 + r.nextInt(50), 20 + r.nextInt(50));
            }
        }

        JPanel p = new JPanel() {
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                for (int i = 0; i < arr.length; i++) {
                    arr[i].draw(g);
                }
            }
        };
        f.add(p);
        f.setVisible(true);
    }

    // ПР5 задание 3: картинка по пути из args[0]
    static void task3Image(String[] args) {
        if (args.length == 0) {
            System.out.println("Нет пути к картинке в args[0]");
            return;
        }
        JFrame f = new JFrame("Image");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(400, 300);
        f.add(new JLabel(new ImageIcon(args[0])));
        f.setVisible(true);
    }

    // ПР5 задание 4: простая анимация
    static int step = 0;

    static void task4Anim() {
        JFrame f = new JFrame("Animation");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(300, 200);

        JPanel p = new JPanel() {
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(Color.BLUE);
                g.fillOval(20 + step * 40, 60, 40, 40);
                g.drawString("Кадр " + (step + 1), 110, 140);
            }
        };
        f.add(p);

        Timer t = new Timer(300, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                step = (step + 1) % 5;
                p.repaint();
            }
        });
        t.start();
        f.setVisible(true);
    }

    // Часть 2: TestDate, Circle, StopWatch + сортировка 100000
    static void task5Static() {
        Date[] dates = new Date[10];
        dates[0] = new Date();
        System.out.println(dates[0]);
        System.out.println(dates[0].toString());

        Random r = new Random();
        Circle[] c = new Circle[5];
        for (int i = 0; i < c.length; i++) {
            c[i] = new Circle(1 + r.nextInt(20));
            System.out.println("r=" + c[i].getRadius() + " s=" + c[i].getArea());
        }
        Circle max = c[0];
        for (int i = 1; i < c.length; i++) {
            if (c[i].getArea() > max.getArea()) max = c[i];
        }
        System.out.println("Макс площадь: " + max.getArea());
        System.out.println("Всего кругов: " + Circle.getNumberOfObjects());

        int[] a = new int[100000];
        for (int i = 0; i < a.length; i++) a[i] = r.nextInt(100000);

        StopWatch sw = new StopWatch();
        sw.start();
        for (int i = 0; i < a.length - 1; i++) {
            int m = i;
            for (int j = i + 1; j < a.length; j++) {
                if (a[j] < a[m]) m = j;
            }
            int tmp = a[i];
            a[i] = a[m];
            a[m] = tmp;
        }
        sw.stop();
        System.out.println("Время сортировки: " + sw.getElapsedTime() + " мс");
    }

    // ПР15 задание 1: калькулятор 2 чисел
    static void task6Calc1() {
        JFrame f = new JFrame("Calc");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(250, 170);
        f.setLayout(new FlowLayout());

        JTextField t1 = new JTextField(10);
        JTextField t2 = new JTextField(10);
        JButton b1 = new JButton("+");
        JButton b2 = new JButton("-");
        JButton b3 = new JButton("*");
        JButton b4 = new JButton("/");

        f.add(new JLabel("1 число"));
        f.add(t1);
        f.add(new JLabel("2 число"));
        f.add(t2);
        f.add(b1);
        f.add(b2);
        f.add(b3);
        f.add(b4);

        ActionListener al = new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double x1 = Double.parseDouble(t1.getText());
                    double x2 = Double.parseDouble(t2.getText());
                    double res = 0;
                    String cmd = e.getActionCommand();
                    if (cmd.equals("+")) res = x1 + x2;
                    if (cmd.equals("-")) res = x1 - x2;
                    if (cmd.equals("*")) res = x1 * x2;
                    if (cmd.equals("/")) {
                        if (x2 == 0) {
                            JOptionPane.showMessageDialog(null, "Деление на 0!");
                            return;
                        }
                        res = x1 / x2;
                    }
                    JOptionPane.showMessageDialog(null, "Result = " + res);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error in Numbers!");
                }
            }
        };
        b1.addActionListener(al);
        b2.addActionListener(al);
        b3.addActionListener(al);
        b4.addActionListener(al);
        f.setVisible(true);
    }

    // ПР15 задание 2: выбор страны JComboBox
    static void task7Combo() {
        JFrame f = new JFrame("Hello Swing");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(320, 140);
        f.setLayout(new FlowLayout());

        String[] s = {"Australia", "China", "England", "Russia"};
        String[] info = {
            "Столица: Канберра",
            "Столица: Пекин",
            "Столица: Лондон",
            "Столица: Москва"
        };
        JComboBox<String> box = new JComboBox<>(s);
        JLabel lbl = new JLabel(info[0]);
        f.add(box);
        f.add(lbl);

        box.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                lbl.setText(info[box.getSelectedIndex()]);
            }
        });
        f.setVisible(true);
    }

    // ПР15 задание 3: меню, 2 кнопки и текстовое поле
    static void task8Menu() {
        JFrame f = new JFrame("Hello Swing");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(320, 220);
        f.setLayout(new BorderLayout());

        JMenuBar mb = new JMenuBar();
        JMenu m1 = new JMenu("Файл");
        JMenuItem miSave = new JMenuItem("Сохранить");
        JMenuItem miExit = new JMenuItem("Выйти");
        m1.add(miSave);
        m1.add(miExit);

        JMenu m2 = new JMenu("Правка");
        JMenuItem miCopy = new JMenuItem("Копировать");
        JMenuItem miCut = new JMenuItem("Вырезать");
        JMenuItem miPaste = new JMenuItem("Вставить");
        m2.add(miCopy);
        m2.add(miCut);
        m2.add(miPaste);

        JMenu m3 = new JMenu("Справка");
        mb.add(m1);
        mb.add(m2);
        mb.add(m3);
        f.setJMenuBar(mb);

        JPanel p = new JPanel(new GridLayout(1, 2));
        JButton b1 = new JButton("Button 1");
        JButton b2 = new JButton("Button 2");
        p.add(b1);
        p.add(b2);

        JTextArea ta = new JTextArea("This is the area you can write text.");
        f.add(p, BorderLayout.NORTH);
        f.add(ta, BorderLayout.CENTER);

        miSave.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { JOptionPane.showMessageDialog(null, "Сохранено"); }
        });
        miExit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { System.exit(0); }
        });
        miCopy.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { ta.copy(); }
        });
        miCut.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { ta.cut(); }
        });
        miPaste.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { ta.paste(); }
        });
        f.setVisible(true);
    }

    // ПР15 задание 4: калькулятор 4x4
    static double num1 = 0;
    static String op = "";

    static void task9CalcGrid() {
        JFrame f = new JFrame("Simple Calculator");
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(250, 230);
        f.setLayout(new BorderLayout());

        JTextField tf = new JTextField();
        f.add(tf, BorderLayout.NORTH);

        JPanel p = new JPanel(new GridLayout(4, 4));
        String[] btns = {"7", "8", "9", "/", "4", "5", "6", "*", "1", "2", "3", "-", "0", ".", "=", "+"};

        for (int i = 0; i < btns.length; i++) {
            String s = btns[i];
            JButton b = new JButton(s);
            b.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    if (s.equals("+") || s.equals("-") || s.equals("*") || s.equals("/")) {
                        num1 = Double.parseDouble(tf.getText());
                        op = s;
                        tf.setText("");
                    } else if (s.equals("=")) {
                        double num2 = Double.parseDouble(tf.getText());
                        double r = 0;
                        if (op.equals("+")) r = num1 + num2;
                        if (op.equals("-")) r = num1 - num2;
                        if (op.equals("*")) r = num1 * num2;
                        if (op.equals("/")) r = num1 / num2;
                        tf.setText("" + r);
                    } else {
                        tf.setText(tf.getText() + s);
                    }
                }
            });
            p.add(b);
        }

        f.add(p, BorderLayout.CENTER);
        f.setVisible(true);
    }
}

abstract class Shape {
    Color color;
    int x, y;
    Shape(Color color, int x, int y) {
        this.color = color;
        this.x = x;
        this.y = y;
    }
    abstract void draw(Graphics g);
}

class CircleShape extends Shape {
    int size;
    CircleShape(Color c, int x, int y, int size) {
        super(c, x, y);
        this.size = size;
    }
    void draw(Graphics g) {
        g.setColor(color);
        g.fillOval(x, y, size, size);
    }
}

class RectShape extends Shape {
    int w, h;
    RectShape(Color c, int x, int y, int w, int h) {
        super(c, x, y);
        this.w = w;
        this.h = h;
    }
    void draw(Graphics g) {
        g.setColor(color);
        g.fillRect(x, y, w, h);
    }
}

class Circle {
    private double radius;
    private static int numberOfObjects = 0;
    Circle(double radius) {
        this.radius = radius;
        numberOfObjects++;
    }
    public double getRadius() { return radius; }
    public static int getNumberOfObjects() { return numberOfObjects; }
    public double getArea() { return radius * radius * Math.PI; }
}

class StopWatch {
    private long startTime;
    private long endTime;
    StopWatch() { startTime = System.currentTimeMillis(); }
    public long getStartTime() { return startTime; }
    public long getEndTime() { return endTime; }
    public void start() { startTime = System.currentTimeMillis(); }
    public void stop() { endTime = System.currentTimeMillis(); }
    public long getElapsedTime() { return endTime - startTime; }
}
