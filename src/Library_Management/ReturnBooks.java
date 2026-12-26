/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Library_Management;

import java.awt.*;
import java.io.File;
import java.io.FileWriter;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Scanner;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author Admin
 */
public class ReturnBooks extends JPanel {

    private final ReturnHistoryStack returnStack = new ReturnHistoryStack();
    private final IssueBooks issueBooks;

    private final File issuesFile = new File("issues.txt");
    private final File booksFile = new File("books.txt");
    private final File historyFile = new File("history.txt");
    private final File finesFile = new File("fines.txt");

    private JTextField memberIdField;
    private JTextField bookIdField;

    public ReturnBooks() {
        this(new IssueBooks());
    }

    public ReturnBooks(IssueBooks issueBooks) {

        this.issueBooks = issueBooks;

        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(245, 247, 250));

        JLabel heading = new JLabel("Return Books");
        heading.setFont(new Font("Arial", Font.BOLD, 25));

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.setBackground(Color.WHITE);
        top.add(heading);

        add(top, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridBagLayout());
        center.setBackground(new Color(245, 247, 250));

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createEmptyBorder(35, 45, 35, 45));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 10, 12, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel formHeading = new JLabel("Book Return Form");
        formHeading.setFont(new Font("Arial", Font.BOLD, 21));

        memberIdField = new JTextField(18);
        bookIdField = new JTextField(18);

        JLabel memberLabel = new JLabel("Member ID:");
        JLabel bookLabel = new JLabel("Book ID:");

        memberLabel.setFont(new Font("Arial", Font.PLAIN, 15));
        bookLabel.setFont(new Font("Arial", Font.PLAIN, 15));

        memberIdField.setFont(new Font("Arial", Font.PLAIN, 15));
        bookIdField.setFont(new Font("Arial", Font.PLAIN, 15));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        form.add(formHeading, gbc);

        gbc.gridwidth = 1;

        gbc.gridx = 0;
        gbc.gridy = 1;
        form.add(memberLabel, gbc);

        gbc.gridx = 1;
        form.add(memberIdField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        form.add(bookLabel, gbc);

        gbc.gridx = 1;
        form.add(bookIdField, gbc);

        JButton returnButton = new JButton("Return Book");
        JButton historyButton = new JButton("Return History");

        returnButton.setFont(new Font("Arial", Font.BOLD, 15));
        historyButton.setFont(new Font("Arial", Font.BOLD, 14));

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttons.setBackground(Color.WHITE);

        buttons.add(returnButton);
        buttons.add(historyButton);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;

        form.add(buttons, gbc);

        center.add(form);
        add(center, BorderLayout.CENTER);

        loadHistory();

        returnButton.addActionListener(e -> findBookForReturn());
        historyButton.addActionListener(e -> openHistoryWindow());
    }

    private IssueRecord findIssuedBook(int memberId, int bookId) {

        try {

            if (!issuesFile.exists()) {
                return null;
            }

            Scanner input = new Scanner(issuesFile);

            while (input.hasNextLine()) {

                String line = input.nextLine();
                String[] data = line.split("\\|", -1);

                if (data.length == 7) {

                    int issueId = Integer.parseInt(data[0]);
                    int savedBookId = Integer.parseInt(data[1]);
                    int savedMemberId = Integer.parseInt(data[2]);

                    if (savedMemberId == memberId
                            && savedBookId == bookId
                            && data[6].equals("Issued")) {

                        IssueRecord record = new IssueRecord(
                                issueId,
                                savedBookId,
                                savedMemberId,
                                LocalDate.parse(data[3]),
                                LocalDate.parse(data[4]),
                                null,
                                data[6]
                        );

                        input.close();
                        return record;
                    }
                }
            }

            input.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Error reading issue records.");
        }

        return null;
    }

    private void findBookForReturn() {

        try {

            int memberId = Integer.parseInt(memberIdField.getText().trim());
            int bookId = Integer.parseInt(bookIdField.getText().trim());

            if (memberId <= 0 || bookId <= 0) {

                JOptionPane.showMessageDialog(this,
                        "Enter valid Member ID and Book ID!");

                return;
            }

            IssueRecord record = findIssuedBook(memberId, bookId);

            if (record == null) {

                JOptionPane.showMessageDialog(this,
                        "No active issue record found for this Member and Book!");

                return;
            }

            openConfirmationWindow(record);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this,
                    "Please enter valid numeric IDs!");
        }
    }

    private long calculateLateDays(LocalDate dueDate, LocalDate returnDate) {

        if (returnDate.isAfter(dueDate)) {
            return ChronoUnit.DAYS.between(dueDate, returnDate);
        }

        return 0;
    }

    private long calculateFine(long lateDays) {

        return lateDays * 10;
    }

    private int getAvailableQuantity(int bookId) {

        try {

            if (!booksFile.exists()) {
                return -1;
            }

            Scanner input = new Scanner(booksFile);

            while (input.hasNextLine()) {

                String[] data = input.nextLine().split("\\|", -1);

                if (data.length == 6
                        && Integer.parseInt(data[0]) == bookId) {

                    int quantity = Integer.parseInt(data[5]);

                    input.close();
                    return quantity;
                }
            }

            input.close();

        } catch (Exception e) {

            return -1;
        }

        return -1;
    }

    private boolean updateBookQuantity(int bookId, int newQuantity) {

        ArrayList<String> lines = new ArrayList<>();

        try {

            if (!booksFile.exists()) {
                return false;
            }

            Scanner input = new Scanner(booksFile);
            boolean found = false;

            while (input.hasNextLine()) {

                String line = input.nextLine();
                String[] data = line.split("\\|", -1);

                if (data.length == 6
                        && Integer.parseInt(data[0]) == bookId) {

                    data[5] = String.valueOf(newQuantity);

                    line = data[0] + "|" + data[1] + "|"
                            + data[2] + "|" + data[3] + "|"
                            + data[4] + "|" + data[5];

                    found = true;
                }

                lines.add(line);
            }

            input.close();

            if (!found) {
                return false;
            }

            FileWriter writer = new FileWriter(booksFile);

            for (int i = 0; i < lines.size(); i++) {
                writer.write(lines.get(i) + "\n");
            }

            writer.close();

            return true;

        } catch (Exception e) {

            return false;
        }
    }

    private boolean updateIssueRecord(int issueId, LocalDate returnDate) {

        ArrayList<String> lines = new ArrayList<>();
        boolean found = false;

        try {

            Scanner input = new Scanner(issuesFile);

            while (input.hasNextLine()) {

                String line = input.nextLine();
                String[] data = line.split("\\|", -1);

                if (data.length == 7
                        && Integer.parseInt(data[0]) == issueId
                        && data[6].equals("Issued")) {

                    data[5] = returnDate.toString();
                    data[6] = "Returned";

                    line = data[0] + "|" + data[1] + "|"
                            + data[2] + "|" + data[3] + "|"
                            + data[4] + "|" + data[5] + "|"
                            + data[6];

                    found = true;
                }

                lines.add(line);
            }

            input.close();

            if (!found) {
                return false;
            }

            FileWriter writer = new FileWriter(issuesFile);

            for (int i = 0; i < lines.size(); i++) {
                writer.write(lines.get(i) + "\n");
            }

            writer.close();

            return true;

        } catch (Exception e) {

            return false;
        }
    }

    private IssueRecord returnBook(int issueId) {

        IssueRecord record = null;

        try {

            Scanner input = new Scanner(issuesFile);

            while (input.hasNextLine()) {

                String[] data = input.nextLine().split("\\|", -1);

                if (data.length == 7
                        && Integer.parseInt(data[0]) == issueId
                        && data[6].equals("Issued")) {

                    record = new IssueRecord(
                            Integer.parseInt(data[0]),
                            Integer.parseInt(data[1]),
                            Integer.parseInt(data[2]),
                            LocalDate.parse(data[3]),
                            LocalDate.parse(data[4]),
                            LocalDate.now(),
                            "Returned"
                    );

                    break;
                }
            }

            input.close();

        } catch (Exception e) {

            return null;
        }

        if (record == null) {
            return null;
        }

        int oldQuantity = getAvailableQuantity(record.getBookId());

        if (oldQuantity < 0) {
            return null;
        }

        if (!updateBookQuantity(record.getBookId(), oldQuantity + 1)) {
            return null;
        }

        if (!updateIssueRecord(issueId, record.getReturnDate())) {

            updateBookQuantity(record.getBookId(), oldQuantity);
            return null;
        }

        return record;
    }

    private void saveFine(IssueRecord record) {

        long lateDays = calculateLateDays(
                record.getDueDate(),
                record.getReturnDate()
        );

        long fineAmount = calculateFine(lateDays);

        if (fineAmount <= 0) {
            return;
        }

        try {

            FileWriter writer = new FileWriter(finesFile, true);

            writer.write(record.getIssueId() + "|"
                    + record.getBookId() + "|"
                    + record.getStudentId() + "|"
                    + record.getDueDate() + "|"
                    + record.getReturnDate() + "|"
                    + lateDays + "|"
                    + fineAmount + "|Pending\n");

            writer.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Fine could not be saved.");
        }
    }

    private void saveHistory(IssueRecord record) {

        try {

            FileWriter writer = new FileWriter(historyFile, true);

            writer.write(record.getIssueId() + "|"
                    + record.getBookId() + "|"
                    + record.getStudentId() + "|"
                    + record.getIssueDate() + "|"
                    + record.getDueDate() + "|"
                    + record.getReturnDate() + "|"
                    + record.getStatus() + "\n");

            writer.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Return saved, but history could not be saved.");
        }
    }

    private void loadHistory() {

        try {

            if (!historyFile.exists()) {
                return;
            }

            Scanner input = new Scanner(historyFile);

            while (input.hasNextLine()) {

                String[] data = input.nextLine().split("\\|", -1);

                if (data.length == 7) {

                    IssueRecord record = new IssueRecord(
                            Integer.parseInt(data[0]),
                            Integer.parseInt(data[1]),
                            Integer.parseInt(data[2]),
                            LocalDate.parse(data[3]),
                            LocalDate.parse(data[4]),
                            LocalDate.parse(data[5]),
                            data[6]
                    );

                    returnStack.push(record);
                }
            }

            input.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Unable to load return history.");
        }
    }

    private void processWaitingQueue() {

        issueBooks.processPendingRequests();
    }

    private void openConfirmationWindow(IssueRecord record) {

        LocalDate returnDate = LocalDate.now();

        long lateDays = calculateLateDays(
                record.getDueDate(),
                returnDate
        );

        long fineAmount = calculateFine(lateDays);

        JDialog dialog = new JDialog(
                (Frame) SwingUtilities.getWindowAncestor(this),
                "Confirm Book Return",
                true
        );

        dialog.setSize(460, 470);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel(
                "Confirm Book Return",
                JLabel.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 20));

        JPanel details = new JPanel(new GridLayout(8, 2, 10, 15));
        details.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        details.add(new JLabel("Issue ID:"));
        details.add(new JLabel(String.valueOf(record.getIssueId())));

        details.add(new JLabel("Member ID:"));
        details.add(new JLabel(String.valueOf(record.getStudentId())));

        details.add(new JLabel("Book ID:"));
        details.add(new JLabel(String.valueOf(record.getBookId())));

        details.add(new JLabel("Issue Date:"));
        details.add(new JLabel(String.valueOf(record.getIssueDate())));

        details.add(new JLabel("Due Date:"));
        details.add(new JLabel(String.valueOf(record.getDueDate())));

        details.add(new JLabel("Return Date:"));
        details.add(new JLabel(String.valueOf(returnDate)));

        details.add(new JLabel("Late Days:"));
        details.add(new JLabel(String.valueOf(lateDays)));

        details.add(new JLabel("Fine Amount:"));
        JLabel fineLabel = new JLabel("Rs. " + fineAmount);
        fineLabel.setFont(new Font("Arial", Font.BOLD, 15));
        details.add(fineLabel);

        JButton confirmButton = new JButton("Confirm Return");
        JButton cancelButton = new JButton("Cancel");

        JPanel buttons = new JPanel();
        buttons.add(confirmButton);
        buttons.add(cancelButton);

        dialog.add(heading, BorderLayout.NORTH);
        dialog.add(details, BorderLayout.CENTER);
        dialog.add(buttons, BorderLayout.SOUTH);

        confirmButton.addActionListener(e -> {

            IssueRecord returnedRecord = returnBook(record.getIssueId());

            if (returnedRecord != null) {

                returnStack.push(returnedRecord);
                saveHistory(returnedRecord);
                saveFine(returnedRecord);

                long actualLateDays = calculateLateDays(
                        returnedRecord.getDueDate(),
                        returnedRecord.getReturnDate()
                );

                long actualFine = calculateFine(actualLateDays);

                JOptionPane.showMessageDialog(dialog,
                        "Book returned successfully!\n"
                        + "Available quantity increased by 1.\n"
                        + "Late Days: " + actualLateDays
                        + "\nFine Amount: Rs. " + actualFine);

                memberIdField.setText("");
                bookIdField.setText("");

                dialog.dispose();

                processWaitingQueue();

            } else {

                JOptionPane.showMessageDialog(dialog,
                        "Return failed! This book may already be returned.");
            }
        });

        cancelButton.addActionListener(e -> dialog.dispose());

        dialog.setVisible(true);
    }

    private void openHistoryWindow() {

        JDialog dialog = new JDialog(
                (Frame) SwingUtilities.getWindowAncestor(this),
                "Return History",
                true
        );

        dialog.setSize(700, 400);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout(10, 10));

        String[] columns = {
            "Issue ID",
            "Book ID",
            "Member ID",
            "Return Date",
            "Status"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(model);
        table.setRowHeight(28);

        returnStack.displayHistory(model);

        dialog.add(new JScrollPane(table), BorderLayout.CENTER);

        JButton closeButton = new JButton("Close");

        JPanel bottom = new JPanel();
        bottom.add(closeButton);

        closeButton.addActionListener(e -> dialog.dispose());

        dialog.add(bottom, BorderLayout.SOUTH);

        dialog.setVisible(true);
    }
}
