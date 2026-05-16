package B5;

import java.util.Scanner;

public class Student {
    private int id;
    private String name;
    private double gpa;

    public final double SCORE_FACTOR = 0.25;
    public static int countStudent;

    public Student() {
        countStudent++;
    }

    public Student(int id, String name, double gpa) {
        this();
        this.id = id;
        this.name = name;
        this.gpa = gpa;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public void input(Scanner scanner){
        System.out.println("Nhap ma sinh vien: ");
        this.id = Integer.parseInt(scanner.nextLine());
        System.out.println("Nhap ten sinh vien: ");
        this.name = scanner.nextLine();
        System.out.println("Nhap gpa: ");
        this.gpa = Double.parseDouble(scanner.nextLine());
    }

    public void print(){
        System.out.printf("ID: %d, Name: %s, GPA: %.2f\n", id, name, gpa);
    }

    public static int getCountStudent() {
        return countStudent;
    }

}
