
package bai3;
public class Book {
    private int id;
    private String title;
    private double price;

    public Book() {
        price = 0;
    }

    public Book(int id, String title, double price) {
        this.id = id;
        this.title = title;
        this.price = price;
    }

    public void display() {
        System.out.println(id + " - " + title + " - " + price);
    }
}
