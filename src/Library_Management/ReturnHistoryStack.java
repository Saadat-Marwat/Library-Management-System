/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Library_Management;
/**
 *
 * @author Admin
 */
public class ReturnHistoryStack {

    private class Node {

        IssueRecord data;
        Node next;

        Node(IssueRecord data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top;

    public ReturnHistoryStack() {
        top = null;
    }

    public void push(IssueRecord record) {

        Node newNode = new Node(record);

        newNode.next = top;
        top = newNode;
    }

    public IssueRecord pop() {

        if (isEmpty()) {
            return null;
        }

        IssueRecord record = top.data;
        top = top.next;

        return record;
    }

    public IssueRecord peek() {

        if (isEmpty()) {
            return null;
        }

        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public void displayHistory(javax.swing.table.DefaultTableModel model) {

        Node current = top;

        while (current != null) {

            IssueRecord record = current.data;

            model.addRow(new Object[]{
                record.getIssueId(),
                record.getBookId(),
                record.getStudentId(),
                record.getReturnDate(),
                record.getStatus()
            });

            current = current.next;
        }
    }

    public void displayHistory() {

        if (isEmpty()) {
            System.out.println("No return history available.");
            return;
        }

        Node current = top;

        while (current != null) {

            IssueRecord record = current.data;

            System.out.println("-----------------------");
            System.out.println("Issue ID: " + record.getIssueId());
            System.out.println("Book ID: " + record.getBookId());
            System.out.println("Student ID: " + record.getStudentId());
            System.out.println("Return Date: " + record.getReturnDate());
            System.out.println("Status: " + record.getStatus());

            current = current.next;
        }
    }
}

