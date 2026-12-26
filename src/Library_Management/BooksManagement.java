/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Library_Management;

import java.util.ArrayList;
/**
 *
 * @author Admin
 */

public class BooksManagement {

    private BookBST bookTree;

    public BooksManagement() {
        bookTree = new BookBST();
    }

    public boolean addBook(Book b) {

        if (b == null || searchBook(b.getBookId()) != null) {
            return false;
        }

        bookTree.insert(b);

        return true;
    }

    public Book searchBook(int id) {

        return bookTree.search(id);
    }

    public boolean updateBook(int id, String title,
            String author, String category, int quantity) {

        Book b = searchBook(id);

        if (b == null || quantity <= 0) {
            return false;
        }

        int issued = b.getTotalQuantity()
                - b.getAvailableQuantity();

        if (quantity < issued) {
            return false;
        }

        b.setTitle(title);
        b.setAuthor(author);
        b.setCategory(category);
        b.setTotalQuantity(quantity);
        b.setAvailableQuantity(quantity - issued);

        return true;
    }

    public boolean deleteBook(int id) {

        Book b = searchBook(id);

        if (b == null) {
            return false;
        }

        bookTree.delete(id);

        return true;
    }

    public ArrayList<Book> getBooksInOrder() {

        return bookTree.getBooksInOrder();
    }

    public BookBST getBookTree() {

        return bookTree;
    }
}
