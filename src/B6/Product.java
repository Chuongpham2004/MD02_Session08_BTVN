package B6;

import java.util.Scanner;

public class Product {
    private int id;
    private String name;
    private double price;

    public static int AUTO_ID = 1;
    public final String WAREHOUSE_CODE = "KHO-01";

    public Product() {
        this.id = AUTO_ID;
        AUTO_ID++;
    }

    public Product(String name, double price) {
        this();
        this.name = name;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public static int getTotalProducts() {
        return AUTO_ID - 1;
    }

    public void input(Scanner scanner) {
        System.out.println("ID sản phẩm được cấp tự động: " + this.id);
        System.out.println("Nhập tên sản phẩm: ");
        this.name = scanner.nextLine();
        do {
            System.out.println("Nhập giá sản phẩm: ");
            try {
                this.price = Double.parseDouble(scanner.nextLine());
                if (this.price > 0) {
                    break;
                } else {
                    System.err.println("Giá sản phẩm phải lớn hơn 0. Vui lòng nhập lại.");
                }
            } catch (NumberFormatException e) {
                System.err.println("Lỗi: Vui lòng nhập một số hợp lệ cho giá sản phẩm!");
            }
        } while (true);
    }

    public void print() {
        System.out.printf("Mã kho: %s | ID: %d | Tên SP: %-15s | Giá: %.2f\n", this.WAREHOUSE_CODE, this.id, this.name, this.price);
    }
}
