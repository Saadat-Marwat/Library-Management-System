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
public class Member {

    private int studentId;
    private String name;
    private String department;
    private String registrationNo;
    private LocalDate membershipStartDate;
    private LocalDate membershipEndDate;

    public Member(int studentId, String name, String department,
            String registrationNo, LocalDate membershipStartDate,
            LocalDate membershipEndDate) {

        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.registrationNo = registrationNo;
        this.membershipStartDate = membershipStartDate;
        this.membershipEndDate = membershipEndDate;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public String getRegistrationNo() {
        return registrationNo;
    }

    public LocalDate getMembershipStartDate() {
        return membershipStartDate;
    }

    public LocalDate getMembershipEndDate() {
        return membershipEndDate;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setRegistrationNo(String registrationNo) {
        this.registrationNo = registrationNo;
    }

    public void setMembershipStartDate(LocalDate membershipStartDate) {
        this.membershipStartDate = membershipStartDate;
    }

    public void setMembershipEndDate(LocalDate membershipEndDate) {
        this.membershipEndDate = membershipEndDate;
    }

    public boolean isMembershipActive() {
        return !LocalDate.now().isAfter(membershipEndDate);
    }

    @Override
    public String toString() {
        return "Student ID: " + studentId
                + "\nName: " + name
                + "\nDepartment: " + department
                + "\nRegistration No: " + registrationNo
                + "\nMembership Start Date: " + membershipStartDate
                + "\nMembership End Date: " + membershipEndDate;
    }
}
