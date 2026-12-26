/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Library_Management;
/**
 *
 * @author Admin
 */
public class RequestQueue {

    private class Node {

        RequestRecord data;
        Node next;

        Node(RequestRecord data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node front;
    private Node rear;

    public RequestQueue() {
        front = null;
        rear = null;
    }

    public void enqueue(RequestRecord request) {

        Node newNode = new Node(request);

        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    public RequestRecord dequeue() {

        if (front == null) {
            return null;
        }

        RequestRecord request = front.data;

        front = front.next;

        if (front == null) {
            rear = null;
        }

        return request;
    }

    public RequestRecord peek() {

        if (front == null) {
            return null;
        }

        return front.data;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public int size() {

        int count = 0;

        Node current = front;

        while (current != null) {
            count++;
            current = current.next;
        }

        return count;
    }

    public void displayQueue() {

        if (front == null) {
            System.out.println("No pending requests.");
            return;
        }

        Node current = front;

        System.out.println("Pending Requests:");

        while (current != null) {

            RequestRecord request = current.data;

            System.out.println(
                "Request ID: " + request.getRequestId()
                + " | Member ID: " + request.getMemberId()
                + " | Book ID: " + request.getBookId()
            );

            current = current.next;
        }
    }
}
