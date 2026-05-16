package B6;

import java.util.Scanner;

public class Main {
    public static Product[] products = new Product[100];
    public static int currentIndex = 0;
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = 0;
        do{
            System.out.println("\n=========== MENU QUAN LY SAN PHAM ===========");
            System.out.println("1. Nhap danh sach san pham");
            System.out.println("2. In danh sach san pham");
            System.out.println("3. Tim san pham co gia cao nhat");
            System.out.println("4. Hien thi tong so san pham da tao");
            System.out.println("0. Thoat");
            System.out.println("Lua chon cua ban");
            try{
                choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        inputProducts(scanner);
                        break;
                    case 2:
                        printProducts();
                        break;
                    case 3:
                        findProductByPriceRange(scanner);
                        break;
                    case 4:
                        countProducts();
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
        }while(true);
    }
    public static void inputProducts(Scanner scanner){
        System.out.println("Nhap so luong san pham muon them: ");
        int n = Integer.parseInt(scanner.nextLine());
        for(int i = 0;i<n;i++){
            products[currentIndex] = new Product();
            products[currentIndex].input(scanner);
            currentIndex++;
        }
        System.out.println("\nDa them " + n + " san pham vao danh sach.");
    }

    public static void printProducts(){
        if(currentIndex == 0){
            System.out.println("Chua co san pham nao trong danh sach.");
            return;
        }
        System.out.println("\nDanh sach san pham:");
        for(int i = 0;i<currentIndex;i++){
            products[i].print();
        }
    }

    public static void findProductByPriceRange(Scanner scanner){
        if(currentIndex == 0){
            System.out.println("Chua co san pham nao trong danh sach.");
            return;
        }
        double minPrice = 0;
        double maxPrice = 0;
        do {
            try {
                System.out.println("Nhap gia thap nhat: ");
                minPrice = Double.parseDouble(scanner.nextLine());
                System.out.println("Nhap gia cao nhat: ");
                maxPrice = Double.parseDouble(scanner.nextLine());
                if (minPrice > 0 && maxPrice > 0 && minPrice <= maxPrice) {
                    break;
                } else {
                    System.err.println("Gia phai lon hon 0 va gia thap nhat phai nho hon hoac bang gia cao nhat. Vui long nhap lai.");
                }
            } catch (NumberFormatException e) {
                System.err.println("Loi: Vui long nhap mot so hop le cho gia!");
            }
        } while (true);

        System.out.println("\nSan pham co gia trong khoang tu " + minPrice + " den " + maxPrice + ":");
        for(int i = 0;i<currentIndex;i++){
            if(products[i].getPrice() >= minPrice && products[i].getPrice() <= maxPrice){
                products[i].print();
            }
        }
    }

    public static void countProducts(){
        if(currentIndex == 0){
            System.out.println("Chua co san pham nao trong danh sach.");
            return;
        }
        System.out.println("\nTong so san pham da tao: " + Product.getTotalProducts());
    }
}
