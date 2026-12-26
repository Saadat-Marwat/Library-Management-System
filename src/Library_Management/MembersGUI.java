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
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import java.util.regex.Pattern;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableRowSorter;
/**
 *
 * @author Admin
 */
public class MembersGUI extends JPanel {

    private MembersManagement membersManagement = new MembersManagement();

    private File file = new File("members.txt");

    private DefaultTableModel model;
    private JTable table;
    private JTextField searchField;

    private JLabel total;
    private JLabel active;

    private final Color BG = new Color(247, 248, 251);
    private final Color NAVY = new Color(20, 30, 52);
    private final Color BLUE = new Color(37, 83, 210);
    private final Color GREEN = new Color(32, 145, 91);

    public MembersGUI() {

        setLayout(new BorderLayout());
        setBackground(BG);

        JPanel header = createHeader();
        add(header, BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(15, 18));
        center.setBackground(BG);
        center.setBorder(new EmptyBorder(20, 25, 20, 25));

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(BG);

        content.add(createInfoCards());
        content.add(Box.createVerticalStrut(18));

        content.add(createActionPanel());
        content.add(Box.createVerticalStrut(18));

        content.add(createTablePanel());

        center.add(content, BorderLayout.CENTER);

        add(center, BorderLayout.CENTER);

        loadMembers();
    }

    private JPanel createHeader() {

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Color.WHITE);
        header.setBorder(new EmptyBorder(15, 30, 15, 30));

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBackground(Color.WHITE);

        JLabel heading = new JLabel("Manage Members");
        heading.setFont(new Font("Arial", Font.BOLD, 26));
        heading.setForeground(NAVY);

        JLabel date = new JLabel(
                LocalDate.now().format(
                        DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy")
                )
        );

        date.setFont(new Font("Arial", Font.PLAIN, 14));
        date.setForeground(new Color(110, 115, 125));

        titlePanel.add(heading);
        titlePanel.add(Box.createVerticalStrut(4));
        titlePanel.add(date);

        JPanel adminPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        adminPanel.setBackground(Color.WHITE);

        JLabel avatar = new JLabel("AD", JLabel.CENTER);
        avatar.setOpaque(true);
        avatar.setBackground(NAVY);
        avatar.setForeground(Color.WHITE);
        avatar.setFont(new Font("Arial", Font.BOLD, 15));
        avatar.setPreferredSize(new Dimension(42, 42));
        avatar.setBorder(BorderFactory.createLineBorder(NAVY, 1, true));

        JPanel adminDetails = new JPanel();
        adminDetails.setLayout(new BoxLayout(adminDetails, BoxLayout.Y_AXIS));
        adminDetails.setBackground(Color.WHITE);

        JLabel admin = new JLabel("Admin");
        admin.setFont(new Font("Arial", Font.BOLD, 14));

        JLabel role = new JLabel("Librarian");
        role.setFont(new Font("Arial", Font.PLAIN, 12));
        role.setForeground(Color.GRAY);

        adminDetails.add(admin);
        adminDetails.add(role);

        adminPanel.add(avatar);
        adminPanel.add(adminDetails);

        header.add(titlePanel, BorderLayout.WEST);
        header.add(adminPanel, BorderLayout.EAST);

        return header;
    }

    private JPanel createInfoCards() {

        JPanel cards = new JPanel(new GridLayout(1, 2, 18, 0));
        cards.setBackground(BG);
        cards.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));
        cards.setPreferredSize(new Dimension(1000, 100));

        JPanel totalCard = createInfoCard(
                "Total Members", "0", "▣",
                new Color(235, 241, 255), BLUE
        );

        JPanel activeCard = createInfoCard(
                "Active Members", "0", "✓",
                new Color(231, 249, 239), GREEN
        );

        total = (JLabel) totalCard.getClientProperty("value");
        active = (JLabel) activeCard.getClientProperty("value");

        cards.add(totalCard);
        cards.add(activeCard);

        return cards;
    }

    private JPanel createInfoCard(
            String title, String value,
            String symbol, Color iconBackground, Color iconColor) {

        JPanel card = new JPanel(new BorderLayout(10, 5));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 224, 230)),
                new EmptyBorder(15, 18, 15, 18)
        ));

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setBackground(Color.WHITE);

        JLabel name = new JLabel(title);
        name.setFont(new Font("Arial", Font.PLAIN, 14));
        name.setForeground(new Color(90, 95, 105));

        JLabel number = new JLabel(value);
        number.setFont(new Font("Arial", Font.BOLD, 24));
        number.setForeground(NAVY);

        textPanel.add(name);
        textPanel.add(Box.createVerticalStrut(5));
        textPanel.add(number);

        JLabel icon = new JLabel(symbol, JLabel.CENTER);
        icon.setOpaque(true);
        icon.setBackground(iconBackground);
        icon.setForeground(iconColor);
        icon.setFont(new Font("Arial", Font.BOLD, 23));
        icon.setPreferredSize(new Dimension(48, 48));

        card.add(textPanel, BorderLayout.CENTER);
        card.add(icon, BorderLayout.EAST);

        card.putClientProperty("value", number);

        return card;
    }

    private JPanel createActionPanel() {

        JPanel panel = new JPanel(new BorderLayout(15, 5));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 224, 230)),
                new EmptyBorder(18, 15, 18, 15)
        ));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        searchPanel.setBackground(Color.WHITE);

        JLabel searchLabel = new JLabel("Search Member:");
        searchLabel.setFont(new Font("Arial", Font.BOLD, 13));
        searchLabel.setForeground(NAVY);

        searchField = new JTextField(25);
        searchField.setFont(new Font("Arial", Font.PLAIN, 13));
        searchField.setForeground(NAVY);
        searchField.setBackground(Color.WHITE);
        searchField.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        JPanel searchBorder = new JPanel(new BorderLayout());
        searchBorder.setBackground(Color.WHITE);
        searchBorder.setBorder(
                BorderFactory.createLineBorder(new Color(100, 115, 140), 2)
        );
        searchBorder.setPreferredSize(new Dimension(300, 42));
        searchBorder.setMinimumSize(new Dimension(300, 42));

        searchBorder.add(searchField, BorderLayout.CENTER);

        searchPanel.add(searchLabel);
        searchPanel.add(searchBorder);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        buttons.setBackground(Color.WHITE);

        JButton add = new JButton("+  Add Member");
        JButton update = new JButton("✎  Update Member");
        JButton delete = new JButton("▤  Delete Member");

        styleButton(add, BLUE, Color.WHITE);
        styleButton(update, new Color(245, 247, 250), NAVY);
        styleButton(delete, new Color(255, 242, 242), new Color(180, 55, 55));

        buttons.add(add);
        buttons.add(update);
        buttons.add(delete);

        panel.add(searchPanel, BorderLayout.WEST);
        panel.add(buttons, BorderLayout.EAST);

        add.addActionListener(e -> openAddDialog());
        update.addActionListener(e -> openUpdateDialog());
        delete.addActionListener(e -> openDeleteDialog());

        return panel;
    }

    private void styleButton(JButton button, Color background, Color foreground) {

        button.setPreferredSize(new Dimension(130, 34));
        button.setBackground(background);
        button.setForeground(foreground);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(215, 219, 226)),
                new EmptyBorder(5, 8, 5, 8)
        ));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private JPanel createTablePanel() {

        JPanel panel = new JPanel(new BorderLayout(10, 12));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 224, 230)),
                new EmptyBorder(18, 20, 15, 20)
        ));

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBackground(Color.WHITE);

        JLabel title = new JLabel("Member Directory");
        title.setFont(new Font("Arial", Font.BOLD, 17));
        title.setForeground(NAVY);

        JLabel subtitle = new JLabel("Showing all registered members");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(new Color(115, 120, 130));

        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(subtitle);

        String[] columns = {
            "Student ID", "Member Name", "Department",
            "Registration No", "Start Date", "Expiry Date", "Status"
        };

        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(29);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setForeground(NAVY);
        table.setGridColor(new Color(230, 232, 237));
        table.setShowVerticalLines(false);
        table.setSelectionBackground(new Color(220, 231, 255));
        table.setSelectionForeground(NAVY);

        JTableHeader tableHeader = table.getTableHeader();
        tableHeader.setFont(new Font("Arial", Font.BOLD, 13));
        tableHeader.setBackground(new Color(243, 245, 249));
        tableHeader.setForeground(NAVY);
        tableHeader.setPreferredSize(new Dimension(0, 32));
        tableHeader.setReorderingAllowed(false);

        DefaultTableCellRenderer renderer = new DefaultTableCellRenderer() {

            @Override
            public Component getTableCellRendererComponent(
                    JTable table, Object value, boolean selected,
                    boolean focused, int row, int column) {

                Component component = super.getTableCellRendererComponent(
                        table, value, selected, focused, row, column
                );

                if (!selected) {
                    component.setBackground(
                            row % 2 == 0
                            ? Color.WHITE
                            : new Color(247, 248, 250)
                    );
                }

                setBorder(new EmptyBorder(0, 8, 0, 8));

                return component;
            }
        };

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(renderer);
        }

        TableRowSorter<DefaultTableModel> sorter =
                new TableRowSorter<>(model);

        table.setRowSorter(sorter);

        searchField.getDocument().addDocumentListener(
                new javax.swing.event.DocumentListener() {

            private void filter() {

                String text = searchField.getText().trim();

                if (text.isEmpty()) {

                    sorter.setRowFilter(null);

                } else {

                    sorter.setRowFilter(
                            RowFilter.regexFilter(
                                    "(?i)" + Pattern.quote(text)
                            )
                    );
                }
            }

            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                filter();
            }

            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                filter();
            }

            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                filter();
            }
        });

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createEmptyBorder());

        panel.add(titlePanel, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    private void loadMembers() {

        model.setRowCount(0);

        membersManagement = new MembersManagement();

        int count = 0;
        int activeCount = 0;

        try {

            if (!file.exists()) {
                file.createNewFile();
            }

            Scanner input = new Scanner(file);

            while (input.hasNextLine()) {

                String line = input.nextLine();

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = line.split("\\|", -1);

                if (data.length == 6) {

                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    String department = data[2];
                    String regNo = data[3];

                    LocalDate startDate = LocalDate.parse(data[4]);
                    LocalDate endDate = LocalDate.parse(data[5]);

                    Member member = new Member(
                            id, name, department, regNo,
                            startDate, endDate
                    );

                    membersManagement.addMember(member);

                    String status = member.isMembershipActive()
                            ? "Active" : "Expired";

                    if (status.equals("Active")) {
                        activeCount++;
                    }

                    model.addRow(new Object[]{
                        id, name, department, regNo,
                        startDate, endDate, status
                    });

                    count++;
                }
            }

            input.close();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this,
                    "Error reading members file: " + ex.getMessage());
        }

        total.setText(String.valueOf(count));
        active.setText(String.valueOf(activeCount));
    }

    private int generateStudentId() {

        int maxId = 0;

        MembersManagement.Node current =
                membersManagement.getFirst();

        while (current != null) {

            if (current.data.getStudentId() > maxId) {
                maxId = current.data.getStudentId();
            }

            current = current.next;
        }

        return maxId + 1;
    }

    private boolean registrationExists(String regNo, int ignoredId) {

        MembersManagement.Node current =
                membersManagement.getFirst();

        while (current != null) {

            if (current.data.getRegistrationNo().equalsIgnoreCase(regNo)
                    && current.data.getStudentId() != ignoredId) {

                return true;
            }

            current = current.next;
        }

        return false;
    }

    private void saveMembers() {

        try {

            FileWriter writer = new FileWriter(file, false);

            MembersManagement.Node current =
                    membersManagement.getFirst();

            while (current != null) {

                Member member = current.data;

                writer.write(
                        member.getStudentId() + "|" +
                        member.getName() + "|" +
                        member.getDepartment() + "|" +
                        member.getRegistrationNo() + "|" +
                        member.getMembershipStartDate() + "|" +
                        member.getMembershipEndDate() + "\n"
                );

                current = current.next;
            }

            writer.close();

        } catch (IOException ex) {

            JOptionPane.showMessageDialog(this,
                    "Error saving members: " + ex.getMessage());
        }
    }

    private JDialog createDialog(String title) {

        JDialog dialog = new JDialog(
                SwingUtilities.getWindowAncestor(this),
                title,
                java.awt.Dialog.ModalityType.APPLICATION_MODAL
        );

        dialog.setLayout(new BorderLayout(10, 10));
        dialog.setSize(430, 350);
        dialog.setResizable(false);
        dialog.setLocationRelativeTo(this);

        return dialog;
    }

    private JPanel createForm() {

        JPanel form = new JPanel(new GridLayout(0, 2, 10, 15));

        form.setBorder(BorderFactory.createEmptyBorder(
                25, 25, 20, 25
        ));

        return form;
    }

    private void addField(JPanel form, String label, JTextField field) {

        form.add(new JLabel(label));
        form.add(field);
    }

    private JPanel createButtons(JButton action, JButton cancel) {

        JPanel buttons = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 15, 10)
        );

        buttons.add(action);
        buttons.add(cancel);

        return buttons;
    }

    private void openAddDialog() {

        JDialog dialog = createDialog("Add Member");

        JPanel form = createForm();

        JTextField name = new JTextField();
        JTextField department = new JTextField();
        JTextField registrationNo = new JTextField();

        addField(form, "Member Name:", name);
        addField(form, "Department:", department);
        addField(form, "Registration No:", registrationNo);

        dialog.add(form, BorderLayout.CENTER);

        JButton save = new JButton("Add Member");
        JButton cancel = new JButton("Cancel");

        dialog.add(createButtons(save, cancel), BorderLayout.SOUTH);

        cancel.addActionListener(e -> dialog.dispose());

        save.addActionListener(e -> {

            String memberName = name.getText().trim();
            String memberDepartment = department.getText().trim();
            String regNo = registrationNo.getText().trim();

            if (memberName.isEmpty() || memberDepartment.isEmpty()
                    || regNo.isEmpty()) {

                JOptionPane.showMessageDialog(dialog,
                        "Please fill all fields.");
                return;
            }

            if (memberName.contains("|") || memberDepartment.contains("|")
                    || regNo.contains("|")) {

                JOptionPane.showMessageDialog(dialog,
                        "The | character is not allowed in member details.");
                return;
            }

            if (registrationExists(regNo, -1)) {

                JOptionPane.showMessageDialog(dialog,
                        "This Registration No already exists.");
                return;
            }

            int generatedId = generateStudentId();

            LocalDate startDate = LocalDate.now();
            LocalDate endDate = startDate.plusYears(1);

            Member member = new Member(
                    generatedId,
                    memberName,
                    memberDepartment,
                    regNo,
                    startDate,
                    endDate
            );

            membersManagement.addMember(member);

            saveMembers();
            loadMembers();

            JOptionPane.showMessageDialog(dialog,
                    "Member Added Successfully!\nStudent ID: "
                    + generatedId
                    + "\nMembership Expiry: " + endDate);

            dialog.dispose();
        });

        dialog.setVisible(true);
    }

    private void openUpdateDialog() {

        JDialog dialog = createDialog("Update Member");

        JPanel form = createForm();

        JTextField id = new JTextField();
        JTextField name = new JTextField();
        JTextField department = new JTextField();
        JTextField registrationNo = new JTextField();

        addField(form, "Student ID:", id);
        addField(form, "Member Name:", name);
        addField(form, "Department:", department);
        addField(form, "Registration No:", registrationNo);

        dialog.add(form, BorderLayout.CENTER);

        JButton updateButton = new JButton("Update Member");
        JButton cancel = new JButton("Cancel");

        dialog.add(createButtons(updateButton, cancel),
                BorderLayout.SOUTH);

        cancel.addActionListener(e -> dialog.dispose());

        updateButton.addActionListener(e -> {

            try {

                int studentId = Integer.parseInt(id.getText().trim());

                Member oldMember =
                        membersManagement.searchMember(studentId);

                if (oldMember == null) {

                    JOptionPane.showMessageDialog(dialog,
                            "Member not found!");
                    return;
                }

                String memberName = name.getText().trim();
                String memberDepartment = department.getText().trim();
                String regNo = registrationNo.getText().trim();

                if (memberName.isEmpty() || memberDepartment.isEmpty()
                        || regNo.isEmpty()) {

                    JOptionPane.showMessageDialog(dialog,
                            "Please fill all fields.");
                    return;
                }

                if (memberName.contains("|") || memberDepartment.contains("|")
                        || regNo.contains("|")) {

                    JOptionPane.showMessageDialog(dialog,
                            "The | character is not allowed in member details.");
                    return;
                }

                if (registrationExists(regNo, studentId)) {

                    JOptionPane.showMessageDialog(dialog,
                            "This Registration No already exists.");
                    return;
                }

                oldMember.setName(memberName);
                oldMember.setDepartment(memberDepartment);
                oldMember.setRegistrationNo(regNo);

                saveMembers();
                loadMembers();

                JOptionPane.showMessageDialog(dialog,
                        "Member Updated Successfully!");

                dialog.dispose();

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(dialog,
                        "Enter a valid Student ID.");
            }
        });

        dialog.setVisible(true);
    }

    private void openDeleteDialog() {

        JDialog dialog = createDialog("Delete Member");

        JPanel form = createForm();

        JTextField id = new JTextField();

        addField(form, "Enter Student ID:", id);

        dialog.add(form, BorderLayout.CENTER);

        JButton deleteButton = new JButton("Delete Member");
        JButton cancel = new JButton("Cancel");

        dialog.add(createButtons(deleteButton, cancel),
                BorderLayout.SOUTH);

        cancel.addActionListener(e -> dialog.dispose());

        deleteButton.addActionListener(e -> {

            try {

                int studentId = Integer.parseInt(id.getText().trim());

                Member member =
                        membersManagement.searchMember(studentId);

                if (member == null) {

                    JOptionPane.showMessageDialog(dialog,
                            "Member not found!");
                    return;
                }

                if (hasActiveIssue(studentId)) {

                    JOptionPane.showMessageDialog(dialog,
                            "This member has an issued book. Return it before deleting the member.");
                    return;
                }

                if (hasPendingRequest(studentId)) {

                    JOptionPane.showMessageDialog(dialog,
                            "This member has a pending book request and cannot be deleted.");
                    return;
                }

                int confirm = JOptionPane.showConfirmDialog(
                        dialog,
                        "Are you sure you want to delete this member?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );

                if (confirm != JOptionPane.YES_OPTION) {
                    return;
                }

                membersManagement.deleteMember(studentId);

                saveMembers();
                loadMembers();

                JOptionPane.showMessageDialog(dialog,
                        "Member Deleted Successfully!");

                dialog.dispose();

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(dialog,
                        "Please enter a valid Student ID.");
            }
        });

        dialog.setVisible(true);
    }

    private boolean hasActiveIssue(int memberId) {

        File issuesFile = new File("issues.txt");

        try {

            if (!issuesFile.exists()) {
                return false;
            }

            Scanner input = new Scanner(issuesFile);

            while (input.hasNextLine()) {

                String[] data = input.nextLine().split("\\|", -1);

                if (data.length == 7
                        && Integer.parseInt(data[2]) == memberId
                        && data[6].equals("Issued")) {

                    input.close();
                    return true;
                }
            }

            input.close();

        } catch (Exception e) {
            return true;
        }

        return false;
    }

    private boolean hasPendingRequest(int memberId) {

        File requestsFile = new File("requests.txt");

        try {

            if (!requestsFile.exists()) {
                return false;
            }

            Scanner input = new Scanner(requestsFile);

            while (input.hasNextLine()) {

                String[] data = input.nextLine().split("\\|", -1);

                if (data.length == 5
                        && Integer.parseInt(data[1]) == memberId
                        && data[4].equals("Pending")) {

                    input.close();
                    return true;
                }
            }

            input.close();

        } catch (Exception e) {
            return true;
        }

        return false;
    }
}
