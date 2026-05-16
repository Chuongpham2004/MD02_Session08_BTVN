package B4;

import java.util.ArrayList;
import java.util.List;

public class Rectangle {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getArea() {
        return width * height;
    }

    public double getPerimeter() {
        return 2 * (width + height);
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public void setWidth(double width) {
        this.width = width;
    }


    public void setHeight(double height) {
        this.height = height;
    }

    public static void main(String[] args) {
        Rectangle[] rectangles = {new Rectangle(3, 4), new Rectangle(5, 2), new Rectangle(4.5, 3.5)};

        for (int i = 0; i < rectangles.length; i++) {
            Rectangle r = rectangles[i];
            System.out.println("Rectangle " + (i + 1) + ": width = " + r.getWidth() + ", height = " + r.getHeight() +
                    ", area = " + r.getArea() + ", perimeter = " + r.getPerimeter());
        }

        double maxArea = rectangles[0].getArea();
        int maxIndex = 0;
        for(int i = 1;i<rectangles.length;i++){
            if(rectangles[i].getArea() > maxArea){
                maxArea = rectangles[i].getArea();
                maxIndex = i;
            }
        }

        Rectangle maxRect = rectangles[maxIndex];
        System.out.println("\nLargest area = " + maxArea + " (Rectangle " + (maxIndex + 1) + ": width=" + maxRect.getWidth() + ", height=" + maxRect.getHeight() + ")");
    }
}
