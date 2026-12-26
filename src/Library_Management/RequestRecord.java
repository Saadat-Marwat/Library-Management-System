/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Library_Management;

import java.time.LocalDate;
/**
 *
 * @author Admin
 */
public class RequestRecord {

    private int requestId;
    private int memberId;
    private int bookId;
    private LocalDate requestDate;
    private String status;

    public RequestRecord(int memberId, int bookId,
            LocalDate requestDate, String status) {

        this.memberId = memberId;
        this.bookId = bookId;
        this.requestDate = requestDate;
        this.status = status;
    }

    public RequestRecord(int requestId, int memberId, int bookId,
            LocalDate requestDate, String status) {

        this.requestId = requestId;
        this.memberId = memberId;
        this.bookId = bookId;
        this.requestDate = requestDate;
        this.status = status;
    }

    public int getRequestId() {
        return requestId;
    }

    public int getMemberId() {
        return memberId;
    }

    public int getBookId() {
        return bookId;
    }

    public LocalDate getRequestDate() {
        return requestDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

