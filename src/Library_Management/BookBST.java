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

public class BookBST {

    class Node {

        Book data;
        Node left;
        Node right;

        Node(Book data) {
            this.data = data;
            left = null;
            right = null;
        }
    }

    private Node root;

    public void insert(Book book) {
        root = insertBook(root, book);
    }

    private Node insertBook(Node current, Book book) {

        if (current == null) {
            return new Node(book);
        }

        if (book.getBookId() < current.data.getBookId()) {
            current.left = insertBook(current.left, book);
        } 
        else if (book.getBookId() > current.data.getBookId()) {
            current.right = insertBook(current.right, book);
        }

        return current;
    }

    public Book search(int bookId) {

        Node current = root;

        while (current != null) {

            if (bookId == current.data.getBookId()) {
                return current.data;
            }

            if (bookId < current.data.getBookId()) {
                current = current.left;
            } 
            else {
                current = current.right;
            }
        }

        return null;
    }

    public void delete(int bookId) {
        root = deleteBook(root, bookId);
    }

    private Node deleteBook(Node current, int bookId) {

        if (current == null) {
            return null;
        }

        if (bookId < current.data.getBookId()) {
            current.left = deleteBook(current.left, bookId);
        } 
        else if (bookId > current.data.getBookId()) {
            current.right = deleteBook(current.right, bookId);
        } 
        else {

            if (current.left == null && current.right == null) {
                return null;
            }

            if (current.left == null) {
                return current.right;
            }

            if (current.right == null) {
                return current.left;
            }

            Node smallest = findSmallest(current.right);

            current.data = smallest.data;

            current.right = deleteBook(
                    current.right,
                    smallest.data.getBookId()
            );
        }

        return current;
    }

    private Node findSmallest(Node current) {

        while (current.left != null) {
            current = current.left;
        }

        return current;
    }
    
    public ArrayList<Book> getBooksInOrder() {

        ArrayList<Book> books = new ArrayList<>();

        inorder(root, books);

        return books;
    }

    private void inorder(Node current, ArrayList<Book> books) {

        if (current != null) {

            inorder(current.left, books);

            books.add(current.data);

            inorder(current.right, books);
        }
    }

    public void displayInorder() {

        ArrayList<Book> books = getBooksInOrder();

        for (int i = 0; i < books.size(); i++) {
            System.out.println(books.get(i));
        }
    }
}
