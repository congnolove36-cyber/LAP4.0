
package bai6;
public class Rectangle {
    private double width, height;

    public Rectangle() {
        width = height = 1;
    }

    public Rectangle(double side) {
        width = height = side;
    }

    public Rectangle(double w, double h) {
        width = w;
        height = h;
    }

    public double getArea() {
        return width * height;
    }
}
