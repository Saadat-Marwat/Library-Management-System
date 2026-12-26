/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Library_Management;

import java.awt.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.border.LineBorder;
import java.util.Scanner;
/**
 *
 * @author Admin
 */
public class IssueBooks extends JPanel {

    File booksFile = new File("books.txt");
    File membersFile = new File("members.txt");
    File issuesFile = new File("issues.txt");
    File requestsFile = new File("requests.txt");

    private IssueHistory history = new IssueHistory();

    JLabel issuedLabel;
    JLabel pendingLabel;
    JLabel availableLabel;

    DefaultTableModel requestModel;
    JTable requestTable;

    public IssueBooks() {

        setLayout(new BorderLayout(15, 18));
        setBackground(new Color(247, 248, 251));

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);
        header.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBackground(Color.WHITE);

        JLabel heading = new JLabel("Issue & Request Books");
        heading.setFont(new Font("Arial", Font.BOLD, 26));
        heading.setForeground(new Color(15, 31, 56));

        JLabel subtitle = new JLabel("Manage book issuing and pending requests");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(new Color(110, 120, 135));

        titlePanel.add(heading);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(subtitle);

        JPanel adminPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        adminPanel.setBackground(Color.WHITE);

        JLabel avatar = new JLabel("AD", JLabel.CENTER);
        avatar.setFont(new Font("Arial", Font.BOLD, 14));
        avatar.setForeground(Color.WHITE);
        avatar.setOpaque(true);
        avatar.setBackground(new Color(37, 99, 235));
        avatar.setPreferredSize(new Dimension(40, 40));

        JPanel adminDetails = new JPanel();
        adminDetails.setLayout(new BoxLayout(adminDetails, BoxLayout.Y_AXIS));
        adminDetails.setBackground(Color.WHITE);

        JLabel adminName = new JLabel("Admin");
        adminName.setFont(new Font("Arial", Font.BOLD, 13));
        adminName.setForeground(new Color(15, 31, 56));

        JLabel adminRole = new JLabel("Librarian");
        adminRole.setFont(new Font("Arial", Font.PLAIN, 11));
        adminRole.setForeground(new Color(110, 120, 135));

        adminDetails.add(adminName);
        adminDetails.add(adminRole);

        adminPanel.add(avatar);
        adminPanel.add(adminDetails);

        header.add(titlePanel, BorderLayout.WEST);
        header.add(adminPanel, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        issuedLabel = new JLabel("0", JLabel.CENTER);
        pendingLabel = new JLabel("0", JLabel.CENTER);
        availableLabel = new JLabel("0", JLabel.CENTER);

        JPanel infoPanel = new JPanel(new GridLayout(1, 3, 18, 0));
        infoPanel.setBackground(new Color(247, 248, 251));
        infoPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));

        infoPanel.add(createInfoCard("Books Issued", issuedLabel));
        infoPanel.add(createInfoCard("Pending Requests", pendingLabel));
        infoPanel.add(createInfoCard("Available Copies", availableLabel));

        JButton issueButton = createIssueButton(
                "Issue Book",
                new Color(219, 234, 254),
                new Color(30, 64, 110)
        );

        JButton historyButton = createIssueButton(
                "Issue History",
                new Color(15, 31, 56),
                Color.WHITE
        );

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.add(issueButton);
        buttonPanel.add(historyButton);

        JPanel actionPanel = new JPanel(new BorderLayout());
actionPanel.setBackground(Color.WHITE);
actionPanel.setPreferredSize(new Dimension(1000, 80));
actionPanel.setMinimumSize(new Dimension(1000, 80));
actionPanel.setBorder(BorderFactory.createCompoundBorder(
        BorderFactory.createLineBorder(new Color(220, 224, 230)),
        BorderFactory.createEmptyBorder(12, 15, 12, 15)
));

        JLabel actionHeading = new JLabel("Book Management Actions");
        actionHeading.setFont(new Font("Arial", Font.BOLD, 14));
        actionHeading.setForeground(new Color(15, 31, 56));

        actionPanel.add(actionHeading, BorderLayout.WEST);
        actionPanel.add(buttonPanel, BorderLayout.EAST);

        JLabel tableHeading = new JLabel("Requests of Books");
        tableHeading.setFont(new Font("Arial", Font.BOLD, 17));
        tableHeading.setForeground(new Color(15, 31, 56));

        JLabel tableSubtitle = new JLabel("View all book requests and their current status");
        tableSubtitle.setFont(new Font("Arial", Font.PLAIN, 12));
        tableSubtitle.setForeground(new Color(110, 120, 135));

        JPanel tableTitlePanel = new JPanel();
        tableTitlePanel.setLayout(new BoxLayout(tableTitlePanel, BoxLayout.Y_AXIS));
        tableTitlePanel.setBackground(Color.WHITE);

        tableTitlePanel.add(tableHeading);
        tableTitlePanel.add(Box.createVerticalStrut(5));
        tableTitlePanel.add(tableSubtitle);

        requestModel = new DefaultTableModel(
                new String[]{
                    "Request ID",
                    "Member ID",
                    "Book ID",
                    "Request Date",
                    "Status"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        requestTable = new JTable(requestModel);
        styleIssueTable(requestTable);

        JScrollPane scrollPane = new JScrollPane(requestTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(Color.WHITE);

        JPanel tablePanel = new JPanel(new BorderLayout(10, 15));
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 224, 230)),
                BorderFactory.createEmptyBorder(18, 20, 15, 20)
        ));

        tablePanel.add(tableTitlePanel, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(new Color(247, 248, 251));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        contentPanel.add(infoPanel);
        contentPanel.add(Box.createVerticalStrut(18));
        contentPanel.add(actionPanel);
        contentPanel.add(Box.createVerticalStrut(18));
        contentPanel.add(tablePanel);

        add(contentPanel, BorderLayout.CENTER);

        issueButton.addActionListener(e -> openIssueWindow());
        historyButton.addActionListener(e -> showIssueHistory());

        updateInformation();
        loadRequestsTable();
    }

    private JPanel createInfoCard(String title, JLabel value) {

        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 224, 230)),
                BorderFactory.createEmptyBorder(15, 18, 15, 18)
        ));

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setBackground(Color.WHITE);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        titleLabel.setForeground(new Color(100, 110, 125));

        value.setFont(new Font("Arial", Font.BOLD, 24));
        value.setForeground(new Color(15, 31, 56));

        textPanel.add(titleLabel);
        textPanel.add(Box.createVerticalStrut(8));
        textPanel.add(value);

        card.add(textPanel, BorderLayout.CENTER);

        return card;
    }

    private JButton createIssueButton(String text, Color background, Color foreground) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setForeground(foreground);
        button.setBackground(background);
        button.setPreferredSize(new Dimension(140, 38));
        button.setFocusPainted(false);
        button.setContentAreaFilled(true);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(new LineBorder(new Color(203, 213, 225), 1, true));

        return button;
    }

    private void styleIssueTable(JTable table) {

        table.setRowHeight(29);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setForeground(new Color(45, 55, 70));
        table.setGridColor(new Color(230, 234, 240));
        table.setShowVerticalLines(false);
        table.setSelectionBackground(new Color(219, 234, 254));
        table.setSelectionForeground(new Color(15, 31, 56));

        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(243, 245, 249));
        table.getTableHeader().setForeground(new Color(15, 31, 56));
        table.getTableHeader().setPreferredSize(new Dimension(0, 35));
        table.getTableHeader().setReorderingAllowed(false);

        table.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {

            @Override
            public Component getTableCellRendererComponent(
                    JTable table, Object value, boolean isSelected,
                    boolean hasFocus, int row, int column) {

                Component component = super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column
                );

                setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));

                if (isSelected) {
                    component.setBackground(new Color(219, 234, 254));
                } else if (row % 2 == 0) {
                    component.setBackground(Color.WHITE);
                } else {
                    component.setBackground(new Color(249, 250, 252));
                }

                return component;
            }
        });
    }

    private boolean memberExists(int memberId) {

        try {

            if (!membersFile.exists()) {
                return false;
            }

            Scanner input = new Scanner(membersFile);

            while (input.hasNextLine()) {

                String[] data = input.nextLine().split("\\|", -1);

                if (data.length == 6) {

                    try {

                        if (Integer.parseInt(data[0]) == memberId) {
                            input.close();
                            return true;
                        }

                    } catch (NumberFormatException e) {
                    }
                }
            }

            input.close();

        } catch (Exception e) {
            return false;
        }

        return false;
    }

    private boolean isMemberActive(int memberId) {

        try {

            if (!membersFile.exists()) {
                return false;
            }

            Scanner input = new Scanner(membersFile);

            while (input.hasNextLine()) {

                String[] data = input.nextLine().split("\\|", -1);

                if (data.length == 6) {

                    try {

                        if (Integer.parseInt(data[0]) == memberId) {

                            LocalDate startDate = LocalDate.parse(data[4]);
                            LocalDate endDate = LocalDate.parse(data[5]);

                            LocalDate today = LocalDate.now();

                            input.close();

                            return !today.isBefore(startDate)
                                    && !today.isAfter(endDate);
                        }

                    } catch (Exception e) {
                    }
                }
            }

            input.close();

        } catch (Exception e) {
            return false;
        }

        return false;
    }

    private int getAvailableQuantity(int bookId) {

        try {

            if (!booksFile.exists()) {
                return -1;
            }

            Scanner input = new Scanner(booksFile);

            while (input.hasNextLine()) {

                String[] data = input.nextLine().split("\\|", -1);

                if (data.length == 6) {

                    try {

                        if (Integer.parseInt(data[0]) == bookId) {

                            int quantity = Integer.parseInt(data[5]);

                            input.close();
                            return quantity;
                        }

                    } catch (NumberFormatException e) {
                    }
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
        boolean found = false;

        try {

            if (!booksFile.exists()) {
                return false;
            }

            Scanner input = new Scanner(booksFile);

            while (input.hasNextLine()) {

                String line = input.nextLine();
                String[] data = line.split("\\|", -1);

                if (data.length == 6) {

                    try {

                        if (Integer.parseInt(data[0]) == bookId) {

                            data[5] = String.valueOf(newQuantity);

                            line = data[0] + "|" + data[1] + "|"
                                    + data[2] + "|" + data[3] + "|"
                                    + data[4] + "|" + data[5];

                            found = true;
                        }

                    } catch (NumberFormatException e) {
                    }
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

    private int generateIssueId() {

        int maxId = 0;

        try {

            if (issuesFile.exists()) {

                Scanner input = new Scanner(issuesFile);

                while (input.hasNextLine()) {

                    String[] data = input.nextLine().split("\\|", -1);

                    try {

                        int id = Integer.parseInt(data[0]);

                        if (id > maxId) {
                            maxId = id;
                        }

                    } catch (Exception e) {
                    }
                }

                input.close();
            }

        } catch (Exception e) {
        }

        return maxId + 1;
    }

    private int generateRequestId() {

        int maxId = 0;

        try {

            if (requestsFile.exists()) {

                Scanner input = new Scanner(requestsFile);

                while (input.hasNextLine()) {

                    String[] data = input.nextLine().split("\\|", -1);

                    try {

                        int id = Integer.parseInt(data[0]);

                        if (id > maxId) {
                            maxId = id;
                        }

                    } catch (Exception e) {
                    }
                }

                input.close();
            }

        } catch (Exception e) {
        }

        return maxId + 1;
    }

    private int createIssue(int memberId, int bookId) {

        int issueId = generateIssueId();

        LocalDate issueDate = LocalDate.now();
        LocalDate dueDate = issueDate.plusDays(14);

        try {

            FileWriter writer = new FileWriter(issuesFile, true);

            writer.write(issueId + "|" + bookId + "|" + memberId
                    + "|" + issueDate + "|" + dueDate
                    + "||Issued\n");

            writer.close();

            return issueId;

        } catch (IOException e) {
            return -1;
        }
    }

    private boolean deleteIssueRecord(int issueId) {

        ArrayList<String> lines = new ArrayList<>();
        boolean found = false;

        try {

            if (!issuesFile.exists()) {
                return false;
            }

            Scanner input = new Scanner(issuesFile);

            while (input.hasNextLine()) {

                String line = input.nextLine();
                String[] data = line.split("\\|", -1);

                if (data.length == 7) {

                    try {

                        if (Integer.parseInt(data[0]) == issueId) {
                            found = true;
                        } else {
                            lines.add(line);
                        }

                    } catch (NumberFormatException e) {
                        lines.add(line);
                    }

                } else {
                    lines.add(line);
                }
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

    private boolean alreadyIssued(int memberId, int bookId) {

        try {

            if (!issuesFile.exists()) {
                return false;
            }

            Scanner input = new Scanner(issuesFile);

            while (input.hasNextLine()) {

                String[] data = input.nextLine().split("\\|", -1);

                if (data.length == 7) {

                    try {

                        int existingBookId = Integer.parseInt(data[1]);
                        int existingMemberId = Integer.parseInt(data[2]);

                        if (existingBookId == bookId
                                && existingMemberId == memberId
                                && data[6].equals("Issued")) {

                            input.close();
                            return true;
                        }

                    } catch (NumberFormatException e) {
                    }
                }
            }

            input.close();

        } catch (Exception e) {
            return false;
        }

        return false;
    }

    private boolean hasPendingRequest(int bookId) {

        try {

            if (!requestsFile.exists()) {
                return false;
            }

            Scanner input = new Scanner(requestsFile);

            while (input.hasNextLine()) {

                String[] data = input.nextLine().split("\\|", -1);

                if (data.length == 5 && data[4].equals("Pending")) {

                    try {

                        if (Integer.parseInt(data[2]) == bookId) {
                            input.close();
                            return true;
                        }

                    } catch (NumberFormatException e) {
                    }
                }
            }

            input.close();

        } catch (Exception e) {
            return false;
        }

        return false;
    }

    private boolean hasDuplicatePendingRequest(int memberId, int bookId) {

        try {

            if (!requestsFile.exists()) {
                return false;
            }

            Scanner input = new Scanner(requestsFile);

            while (input.hasNextLine()) {

                String[] data = input.nextLine().split("\\|", -1);

                if (data.length == 5 && data[4].equals("Pending")) {

                    try {

                        if (Integer.parseInt(data[1]) == memberId
                                && Integer.parseInt(data[2]) == bookId) {

                            input.close();
                            return true;
                        }

                    } catch (NumberFormatException e) {
                    }
                }
            }

            input.close();

        } catch (Exception e) {
            return false;
        }

        return false;
    }

    private void openIssueWindow() {

        JDialog dialog = new JDialog(
                (Frame) SwingUtilities.getWindowAncestor(this),
                "Issue Book",
                true
        );

        dialog.setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel("Enter Book Details", JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 20));

        JPanel formPanel = new JPanel(new GridLayout(2, 2, 10, 20));
        formPanel.setBorder(
                BorderFactory.createEmptyBorder(25, 30, 20, 30)
        );

        JLabel memberLabel = new JLabel("Member ID:");
        JTextField memberField = new JTextField();

        JLabel bookLabel = new JLabel("Book ID:");
        JTextField bookField = new JTextField();

        formPanel.add(memberLabel);
        formPanel.add(memberField);

        formPanel.add(bookLabel);
        formPanel.add(bookField);

        JButton submitButton = new JButton("Submit");
        JButton cancelButton = new JButton("Cancel");

        JPanel buttonPanel = new JPanel(new FlowLayout());

        buttonPanel.add(submitButton);
        buttonPanel.add(cancelButton);

        dialog.add(heading, BorderLayout.NORTH);
        dialog.add(formPanel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);

        submitButton.addActionListener(e -> {

            try {

                int memberId = Integer.parseInt(memberField.getText().trim());
                int bookId = Integer.parseInt(bookField.getText().trim());

                if (memberId <= 0 || bookId <= 0) {

                    JOptionPane.showMessageDialog(dialog,
                            "IDs must be greater than zero.");

                    return;
                }

                if (!memberExists(memberId)) {

                    JOptionPane.showMessageDialog(dialog,
                            "Member does not exist.");

                    return;
                }

                if (!isMemberActive(memberId)) {

                    JOptionPane.showMessageDialog(dialog,
                            "Membership is expired or not yet active.\n"
                            + "Please renew the membership first.");

                    return;
                }

                if (getAvailableQuantity(bookId) == -1) {

                    JOptionPane.showMessageDialog(dialog,
                            "Book does not exist.");

                    return;
                }

                if (alreadyIssued(memberId, bookId)) {

                    JOptionPane.showMessageDialog(dialog,
                            "This member already has this book issued.");

                    return;
                }

                if (hasDuplicatePendingRequest(memberId, bookId)) {

                    JOptionPane.showMessageDialog(dialog,
                            "This member already has a pending request.");

                    return;
                }

                int requestId = generateRequestId();

                LocalDate requestDate = LocalDate.now();

                RequestRecord request = new RequestRecord(
                        requestId,
                        memberId,
                        bookId,
                        requestDate,
                        "Pending"
                );

                FileWriter writer = new FileWriter(requestsFile, true);

                writer.write(request.getRequestId() + "|"
                        + request.getMemberId() + "|"
                        + request.getBookId() + "|"
                        + request.getRequestDate() + "|"
                        + request.getStatus() + "\n");

                writer.close();
                processPendingRequests();

                String status = getRequestStatus(requestId);

                if (status.equals("Issued")) {

                    JOptionPane.showMessageDialog(dialog,
                            "Book issued successfully!\n"
                            + "Issue Date: " + LocalDate.now()
                            + "\nDue Date: " + LocalDate.now().plusDays(14));

                } else {

                    JOptionPane.showMessageDialog(dialog,
                            "Book is not currently available.\n"
                            + "Your request has been added to the waiting queue.\n"
                            + "Request ID: " + requestId);
                }

                updateInformation();
                loadRequestsTable();

                dialog.dispose();

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(dialog,
                        "Please enter valid numeric IDs.");

            } catch (IOException ex) {

                JOptionPane.showMessageDialog(dialog,
                        "Unable to save request.");
            }
        });

        cancelButton.addActionListener(e -> dialog.dispose());

        dialog.setSize(430, 280);
        dialog.setResizable(false);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private String getRequestStatus(int requestId) {

        try {

            if (!requestsFile.exists()) {
                return "";
            }

            Scanner input = new Scanner(requestsFile);

            while (input.hasNextLine()) {

                String[] data = input.nextLine().split("\\|", -1);

                if (data.length == 5) {

                    try {

                        if (Integer.parseInt(data[0]) == requestId) {

                            input.close();
                            return data[4];
                        }

                    } catch (NumberFormatException e) {
                    }
                }
            }

            input.close();

        } catch (Exception e) {
        }

        return "";
    }

    private void loadRequestsTable() {

        requestModel.setRowCount(0);

        try {

            if (requestsFile.exists()) {

                Scanner input = new Scanner(requestsFile);

                while (input.hasNextLine()) {

                    String[] data = input.nextLine().split("\\|", -1);

                    if (data.length == 5) {

                        requestModel.addRow(new Object[]{
                            data[0],
                            data[1],
                            data[2],
                            data[3],
                            data[4]
                        });
                    }
                }
                input.close();
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Unable to load requests.");
        }
    }

    private RequestQueue loadPendingQueue() {

        RequestQueue queue = new RequestQueue();

        try {

            if (requestsFile.exists()) {

                Scanner input = new Scanner(requestsFile);

                while (input.hasNextLine()) {

                    String[] data = input.nextLine().split("\\|", -1);

                    if (data.length == 5 && data[4].equals("Pending")) {

                        try {

                            RequestRecord request = new RequestRecord(
                                    Integer.parseInt(data[0]),
                                    Integer.parseInt(data[1]),
                                    Integer.parseInt(data[2]),
                                    LocalDate.parse(data[3]),
                                    data[4]
                            );

                            queue.enqueue(request);

                        } catch (Exception e) {
                        }
                    }
                }

                input.close();
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Unable to load requests.");
        }

        return queue;
    }

    private boolean updateRequestStatus(int requestId, String newStatus) {

        ArrayList<String> lines = new ArrayList<>();
        boolean found = false;

        try {

            if (!requestsFile.exists()) {
                return false;
            }

            Scanner input = new Scanner(requestsFile);

            while (input.hasNextLine()) {

                String line = input.nextLine();
                String[] data = line.split("\\|", -1);

                if (data.length == 5) {

                    try {

                        if (Integer.parseInt(data[0]) == requestId) {

                            data[4] = newStatus;

                            line = data[0] + "|" + data[1] + "|"
                                    + data[2] + "|" + data[3] + "|"
                                    + data[4];

                            found = true;
                        }

                    } catch (NumberFormatException e) {
                    }
                }

                lines.add(line);
            }

            input.close();

            if (!found) {
                return false;
            }

            FileWriter writer = new FileWriter(requestsFile);

            for (int i = 0; i < lines.size(); i++) {
                writer.write(lines.get(i) + "\n");
            }

            writer.close();

            return true;

        } catch (Exception e) {
            return false;
        }
    }

    public void processPendingRequests() {

        RequestQueue queue = loadPendingQueue();

        int totalRequests = queue.size();

        for (int i = 0; i < totalRequests; i++) {

            RequestRecord request = queue.dequeue();

            if (request == null) {
                continue;
            }

            int memberId = request.getMemberId();
            int bookId = request.getBookId();

            if (!memberExists(memberId)
                    || !isMemberActive(memberId)
                    || getAvailableQuantity(bookId) == -1) {

                updateRequestStatus(request.getRequestId(), "Cancelled");
                continue;
            }

            if (alreadyIssued(memberId, bookId)) {

                updateRequestStatus(request.getRequestId(), "Cancelled");
                continue;
            }

            int quantity = getAvailableQuantity(bookId);

            if (quantity <= 0) {
                continue;
            }

            if (!updateBookQuantity(bookId, quantity - 1)) {
                continue;
            }

            int issueId = createIssue(memberId, bookId);

            if (issueId == -1) {

                updateBookQuantity(bookId, quantity);
                continue;
            }

            if (!updateRequestStatus(request.getRequestId(), "Issued")) {

                deleteIssueRecord(issueId);
                updateBookQuantity(bookId, quantity);
            }
        }

        history.loadHistory();
        updateInformation();
        loadRequestsTable();
    }

    private void showIssueHistory() {

        history.loadHistory();

        JDialog dialog = new JDialog(
                (Frame) SwingUtilities.getWindowAncestor(this),
                "Issue History",
                true
        );

        dialog.setLayout(new BorderLayout(10, 10));
        dialog.setSize(800, 400);
        dialog.setLocationRelativeTo(this);

        JLabel heading = new JLabel("Issued Books History", JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 20));

        String[] columns = {
            "Issue ID",
            "Member ID",
            "Book ID",
            "Issue Date",
            "Due Date",
            "Return Date",
            "Status"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        ArrayList<IssueRecord> records = history.getHistory();

        for (int i = 0; i < records.size(); i++) {

            IssueRecord record = records.get(i);

            String returnDate = "";

            if (record.getReturnDate() != null) {
                returnDate = record.getReturnDate().toString();
            }

            model.addRow(new Object[]{
                record.getIssueId(),
                record.getStudentId(),
                record.getBookId(),
                record.getIssueDate(),
                record.getDueDate(),
                returnDate,
                record.getStatus()
            });
        }

        JTable table = new JTable(model);
        table.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(table);

        JButton closeButton = new JButton("Close");

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(closeButton);

        dialog.add(heading, BorderLayout.NORTH);
        dialog.add(scrollPane, BorderLayout.CENTER);
        dialog.add(bottomPanel, BorderLayout.SOUTH);

        closeButton.addActionListener(e -> dialog.dispose());

        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void updateInformation() {

        int issuedCount = 0;
        int pendingCount = 0;
        int availableCount = 0;

        try {

            if (issuesFile.exists()) {

                Scanner input = new Scanner(issuesFile);

                while (input.hasNextLine()) {

                    String[] data = input.nextLine().split("\\|", -1);

                    if (data.length == 7 && data[6].equals("Issued")) {
                        issuedCount++;
                    }
                }

                input.close();
            }

            if (requestsFile.exists()) {

                Scanner input = new Scanner(requestsFile);

                while (input.hasNextLine()) {

                    String[] data = input.nextLine().split("\\|", -1);

                    if (data.length == 5 && data[4].equals("Pending")) {
                        pendingCount++;
                    }
                }

                input.close();
            }

            if (booksFile.exists()) {

                Scanner input = new Scanner(booksFile);

                while (input.hasNextLine()) {

                    String[] data = input.nextLine().split("\\|", -1);

                    if (data.length == 6) {

                        try {
                            availableCount += Integer.parseInt(data[5]);
                        } catch (NumberFormatException e) {
                        }
                    }
                }

                input.close();
            }

        } catch (Exception e) {
        }

        issuedLabel.setText("Books Issued: " + issuedCount);
        pendingLabel.setText("Pending Requests: " + pendingCount);
        availableLabel.setText("Available Copies: " + availableCount);
    }
}
