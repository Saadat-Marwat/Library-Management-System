/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Library_Management;

import java.awt.*;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author Admin
 */

public class FinesGUI extends JPanel {

    private final Color BG_COLOR = new Color(246, 248, 252);
    private final Color NAVY = new Color(15, 31, 56);
    private final Color MUTED = new Color(100, 116, 139);
    private final Color BORDER = new Color(224, 231, 240);

    private final File finesFile = new File("fines.txt");
    private final File membersFile = new File("members.txt");
    private final File booksFile = new File("books.txt");

    private JLabel collectedValue;
    private JLabel pendingValue;
    private JLabel updatedLabel;

    private JTable finesTable;
    private DefaultTableModel tableModel;

    private ArrayList<String[]> fineRecords = new ArrayList<>();

    public FinesGUI() {

        setLayout(new BorderLayout(0, 18));
        setBackground(BG_COLOR);
        setBorder(new EmptyBorder(20, 25, 15, 25));

        add(createHeader(), BorderLayout.NORTH);
        add(createBody(), BorderLayout.CENTER);
        add(createFooter(), BorderLayout.SOUTH);

        refreshFines();
    }

    private JPanel createHeader() {

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JLabel title = new JLabel("Fines");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(NAVY);

        JLabel date = new JLabel(
                java.time.LocalDate.now().format(
                        java.time.format.DateTimeFormatter.ofPattern(
                                "EEEE, d MMMM yyyy"
                        )
                )
        );

        date.setFont(new Font("Arial", Font.PLAIN, 14));
        date.setForeground(MUTED);

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setOpaque(false);

        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(4));
        titlePanel.add(date);

        header.add(titlePanel, BorderLayout.WEST);

        return header;
    }

    private JPanel createBody() {

        JPanel body = new JPanel(new BorderLayout(0, 20));
        body.setOpaque(false);

        JPanel summaryPanel = new JPanel(new GridLayout(1, 2, 18, 0));
        summaryPanel.setOpaque(false);

        collectedValue = new JLabel("Rs. 0");
        pendingValue = new JLabel("Rs. 0");

        summaryPanel.add(createSummaryCard(
                "Total Fines Collected", collectedValue, "✓"
        ));

        summaryPanel.add(createSummaryCard(
                "Pending Fines", pendingValue, "!"
        ));

        body.add(summaryPanel, BorderLayout.NORTH);
        body.add(createTableCard(), BorderLayout.CENTER);

        return body;
    }

    private JPanel createSummaryCard(
            String heading, JLabel value, String iconText) {

        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1, true),
                new EmptyBorder(22, 24, 22, 24)
        ));

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);

        JLabel title = new JLabel(heading);
        title.setFont(new Font("Arial", Font.PLAIN, 14));
        title.setForeground(MUTED);

        value.setFont(new Font("Arial", Font.BOLD, 29));
        value.setForeground(NAVY);

        textPanel.add(title);
        textPanel.add(Box.createVerticalStrut(7));
        textPanel.add(value);

        JLabel icon = new JLabel(iconText, SwingConstants.CENTER);
        icon.setFont(new Font("Arial", Font.BOLD, 20));
        icon.setForeground(new Color(37, 99, 235));
        icon.setPreferredSize(new Dimension(45, 45));
        icon.setBorder(BorderFactory.createLineBorder(BORDER, 1, true));

        card.add(textPanel, BorderLayout.WEST);
        card.add(icon, BorderLayout.EAST);

        return card;
    }

    private JPanel createTableCard() {

        JPanel card = new JPanel(new BorderLayout(0, 15));
        card.setBackground(Color.WHITE);

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1, true),
                new EmptyBorder(20, 22, 18, 22)
        ));

        JLabel heading = new JLabel("Outstanding & Recent Fines");
        heading.setFont(new Font("Arial", Font.BOLD, 18));
        heading.setForeground(NAVY);

        String columns[] = {
            "Member", "Book", "Days Late", "Fine Amount", "Status"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        finesTable = new JTable(tableModel);
        finesTable.setRowHeight(30);
        finesTable.setFont(new Font("Arial", Font.PLAIN, 14));
        finesTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollPane = new JScrollPane(finesTable);

        JButton paidButton = new JButton("Mark Selected as Paid");
        paidButton.addActionListener(e -> markAsPaid());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setOpaque(false);
        buttonPanel.add(paidButton);

        card.add(heading, BorderLayout.NORTH);
        card.add(scrollPane, BorderLayout.CENTER);
        card.add(buttonPanel, BorderLayout.SOUTH);

        return card;
    }

    private JPanel createFooter() {

        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);

        updatedLabel = new JLabel("Last updated: ");
        updatedLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        updatedLabel.setForeground(MUTED);

        footer.add(updatedLabel, BorderLayout.WEST);

        return footer;
    }

    private String getMemberName(String memberId) {

        try {

            if (membersFile.exists()) {

                Scanner input = new Scanner(membersFile);

                while (input.hasNextLine()) {

                    String data[] = input.nextLine().split("\\|", -1);

                    if (data.length == 6 && data[0].equals(memberId)) {
                        input.close();
                        return data[1];
                    }
                }

                input.close();
            }

        } catch (Exception e) {
        }

        return "Member " + memberId;
    }

    private String getBookTitle(String bookId) {

        try {

            if (booksFile.exists()) {

                Scanner input = new Scanner(booksFile);

                while (input.hasNextLine()) {

                    String data[] = input.nextLine().split("\\|", -1);

                    if (data.length == 6 && data[0].equals(bookId)) {
                        input.close();
                        return data[1];
                    }
                }

                input.close();
            }

        } catch (Exception e) {
        }

        return "Book " + bookId;
    }

    public void refreshFines() {

        tableModel.setRowCount(0);
        fineRecords.clear();

        int collected = 0;
        int pending = 0;

        try {

            if (finesFile.exists()) {

                Scanner input = new Scanner(finesFile);

                while (input.hasNextLine()) {

                    String data[] = input.nextLine().split("\\|", -1);

                    if (data.length == 8) {

                        int lateDays = Integer.parseInt(data[5]);
                        int fineAmount = Integer.parseInt(data[6]);
                        String status = data[7];

                        if (status.equalsIgnoreCase("Paid")) {
                            collected += fineAmount;
                        } else if (status.equalsIgnoreCase("Pending")) {
                            pending += fineAmount;
                        }

                        String memberName = getMemberName(data[2]);
                        String bookTitle = getBookTitle(data[1]);

                        tableModel.addRow(new Object[]{
                            memberName,
                            bookTitle,
                            lateDays + " Days",
                            "Rs. " + fineAmount,
                            status
                        });

                        fineRecords.add(data);
                    }
                }

                input.close();
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error reading fines file."
            );
        }

        collectedValue.setText("Rs. " + collected);
        pendingValue.setText("Rs. " + pending);

        updatedLabel.setText(
                "Last updated: "
                + java.time.LocalDate.now().format(
                        java.time.format.DateTimeFormatter.ofPattern(
                                "d MMMM yyyy"
                        )
                )
        );
    }

    private void markAsPaid() {

        int selectedRow = finesTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a fine first."
            );

            return;
        }

        String[] selectedRecord = fineRecords.get(selectedRow);

        if (selectedRecord[7].equalsIgnoreCase("Paid")) {

            JOptionPane.showMessageDialog(
                    this,
                    "This fine has already been paid."
            );

            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to mark this fine as paid?",
                "Confirm Payment",
                JOptionPane.YES_NO_OPTION
        );

        if (choice != JOptionPane.YES_OPTION) {
            return;
        }

        ArrayList<String> records = new ArrayList<>();

        try {

            if (finesFile.exists()) {

                Scanner input = new Scanner(finesFile);

                while (input.hasNextLine()) {

                    String line = input.nextLine();
                    String data[] = line.split("\\|", -1);

                    if (data.length == 8
                            && data[0].equals(selectedRecord[0])) {

                        data[7] = "Paid";
                        line = String.join("|", data);
                    }

                    records.add(line);
                }

                input.close();
            }

            FileWriter output = new FileWriter(finesFile, false);

            for (String record : records) {
                output.write(record + System.lineSeparator());
            }

            output.close();

            JOptionPane.showMessageDialog(
                    this,
                    "Fine payment updated successfully."
            );

            refreshFines();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error updating fine payment."
            );
        }
    }
}
