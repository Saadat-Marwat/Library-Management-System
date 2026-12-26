/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Library_Management;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;
/**
 *
 * @author Admin
 */
public class IssueHistory {

    private class Node {

        IssueRecord data;
        Node next;

        Node(IssueRecord data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top;

    public IssueHistory() {
        top = null;
    }

    public void push(IssueRecord record) {

        Node newNode = new Node(record);

        if(top==null){
            top=newNode;
        }
        else{
            newNode.next = top;
            top = newNode;
        }
    }

    public IssueRecord pop() {

        if (top == null) {
            return null;
        }

        IssueRecord record = top.data;
        top = top.next;

        return record;
    }

    public IssueRecord peek() {

        if (top == null) {
            return null;
        }

        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public void loadHistory() {

        top = null;

        File file = new File("issues.txt");

        try {

            if (!file.exists()) {
                return;
            }

            Scanner input = new Scanner(file);

            while (input.hasNextLine()) {

                String line = input.nextLine();
                String[] data = line.split("\\|", -1);

                if (data.length == 7) {

                    int issueId = Integer.parseInt(data[0]);
                    int bookId = Integer.parseInt(data[1]);
                    int studentId = Integer.parseInt(data[2]);

                    LocalDate issueDate = LocalDate.parse(data[3]);
                    LocalDate dueDate = LocalDate.parse(data[4]);

                    LocalDate returnDate = null;

                    if (!data[5].isEmpty()) {
                        returnDate = LocalDate.parse(data[5]);
                    }

                    String status = data[6];

                    IssueRecord record = new IssueRecord(
                            issueId,
                            bookId,
                            studentId,
                            issueDate,
                            dueDate,
                            returnDate,
                            status
                    );

                    push(record);
                }
            }

            input.close();

        } catch (Exception e) {

            System.out.println("Unable to load issue history.");
        }
    }

    public ArrayList<IssueRecord> getHistory() {

        ArrayList<IssueRecord> records = new ArrayList<>();

        Node current = top;

        while (current != null) {

            records.add(current.data);
            current = current.next;
        }

        return records;
    }

    public int size() {

        int count = 0;
        Node current = top;

        while (current != null) {
            count++;
            current = current.next;
        }

        return count;
    }
}

