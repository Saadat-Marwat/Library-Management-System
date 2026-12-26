/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Library_Management;
/**
 *
 * @author Admin
 */
public class Book {

    private static int nextId = 101;
    
    private int bookId;
    private String title;
    private String author;
    private String category;
    private int totalQuantity;
    private int availableQuantity;

    public Book( String title, String author,
            String category, int totalQuantity,
            int availableQuantity) {

        this.bookId = nextId++;
        this.title = title;
        this.author = author;
        this.category = category;
        this.totalQuantity = totalQuantity;
        this.availableQuantity = availableQuantity;
    }

    public Book(int bookId, String title, String author) {

        this.bookId = bookId;

        this.title = title;
        this.author = author;

        if (bookId >= nextId) {
            nextId = bookId + 1;
        }
    }
    
    public Book(int id,String title, String author, String category, int quantity,int qty) {
        this.bookId = id;
        this.title = title;
        this.author = author;
        this.category = category;
        this.totalQuantity = quantity;
        this.availableQuantity = qty;
    }
    
    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getCategory() {
        return category;
    }

    public int getTotalQuantity() {
        return totalQuantity;
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setTotalQuantity(int totalQuantity) {
        this.totalQuantity = totalQuantity;
    }

    public void setAvailableQuantity(int availableQuantity) {
        this.availableQuantity = availableQuantity;
    }

    public static void setNextId(int id) {
        nextId = id;
    }
    
    @Override
    public String toString() {
        return "Book ID: " + bookId +
                "\nTitle: " + title +
                "\nAuthor: " + author +
                "\nCategory: " + category +
                "\nTotal Quantity: " + totalQuantity +
                "\nAvailable Quantity: " + availableQuantity;
    }
}
