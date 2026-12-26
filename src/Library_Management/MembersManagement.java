/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Library_Management;
/**
 *
 * @author Admin
 */
public class MembersManagement {

    private Node first, last;

    public MembersManagement() {
        first = last = null;
    }

    public boolean addMember(Member m) {

        if (m == null || searchMember(m.getStudentId()) != null) {
            return false;
        }

        Node cur = new Node();
        cur.data = m;
        cur.next = null;

        if (first == null) {
            first=cur; 
            last = cur;
        } else {
            last.next = cur;
            last = cur;
        }

        return true;
    }

    public boolean addAtFirst(Member m) {

        if (m == null || searchMember(m.getStudentId()) != null) {
            return false;
        }

        Node cur = new Node();
        cur.data = m;

        if (first == null) {
            first = last = cur;
        } else {
            cur.next = first;
            first = cur;
        }

        return true;
    }

    public Member searchMember(int id) {

        Node cur = first;

        while (cur != null) {

            if (cur.data.getStudentId() == id) {
                return cur.data;
            }

            cur = cur.next;
        }

        return null;
    }

    public boolean updateMember(int id, String name,
            String department, String registrationNo) {

        Member m = searchMember(id);

        if (m == null) {
            return false;
        }

        m.setName(name);
        m.setDepartment(department);
        m.setRegistrationNo(registrationNo);

        return true;
    }

    public boolean deleteMember(int id) {

        if (first == null) {
            return false;
        }

        if (first.data.getStudentId() == id) {

            first = first.next;

            if (first == null) {
                last = null;
            }

            return true;
        }

        Node cur = first;

        while (cur.next != null) {

            if (cur.next.data.getStudentId() == id) {

                Node temp = cur.next;

                cur.next = temp.next;

                if (temp == last) {
                    last = cur;
                }

                return true;
            }

            cur = cur.next;
        }

        return false;
    }

    public Node getFirst() {
        return first;
    }

    public class Node {

        public Member data;
        public Node next;
    }
}