package B5;

import java.util.Scanner;

public class Main {
    public static Student[] students = new Student[100];
    public static int currentIndex = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;
        do {
            System.out.println("\n=========== MENU QUAN LY SINH VIEN ===========");
            System.out.println("1. Nhap danh sach sinh vien");
            System.out.println("2. In danh sach sinh vien");
            System.out.println("3. Tim sinh vien co GPA cao nhat");
            System.out.println("4. Hien thi tong so sinh vien da tao");
            System.out.println("0. Thoat");
            System.out.println("Lua chon cua ban");
            try{
                choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        inputStudents(scanner);
                        break;
                    case 2:
                        printStudents();
                        break;
                    case 3:
                        findMaxGpaStudent();
                        break;
                    case 4:
                        countStudents();
                        break;
                    case 0:
                        System.exit(0);
                        break;
                        default:
                            System.err.println("Lua chon khong hop le! Vui long chon lai.");
                            break;

                }
            }catch(NumberFormatException e){
                System.err.println("Loi: Vui long nhap so nguyen!");
            }
        } while (true);
    }
    public static void inputStudents(Scanner scanner) {
        System.out.println("Nhap so luong sinh vien muon them: ");
        int n = Integer.parseInt(scanner.nextLine());
        for(int i = 0;i<n;i++){
            System.out.println("\nNhap thong tin sinh vien thu " + (i+1) + ":");
            students[currentIndex] = new Student();
            students[currentIndex].input(scanner);
            currentIndex++;
        }
        System.out.println("\nDa them " + n + " sinh vien vao danh sach.");
    }

    public static void printStudents(){
        if(currentIndex == 0 ){
            System.out.println("\nDanh sach sinh vien trong!");
            return;
        }
        System.out.println("\n=========== DANH SACH SINH VIEN ===========");
        for(int i = 0;i<currentIndex;i++){
            students[i].print();
        }
    }

    public static void findMaxGpaStudent(){
        if(currentIndex == 0){
            System.out.println("\nDanh sach sinh vien trong!");
            return;
        }
        double maxGpa = students[0].getGpa();
        for(int i = 0;i<currentIndex;i++){
            if(students[i].getGpa() > maxGpa){
                maxGpa = students[i].getGpa();
            }
        }

        System.out.println("\nSinh vien co GPA cao nhat (" + maxGpa + "):");
        for(int i = 0;i<currentIndex;i++){
            if(students[i].getGpa() == maxGpa){
                maxGpa = students[i].getGpa();
                students[i].print();
            }
        }
    }

    public static void countStudents(){
        System.out.println("\nTong so sinh vien da tao: " + Student.getCountStudent());
    }
}
