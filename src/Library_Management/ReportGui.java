/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Library_Management;

import java.awt.*;
import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
/**
 *
 * @author Admin
 */
public class ReportGui extends JPanel {

    private static final Color BG_COLOR = new Color(244, 247, 251);
    private static final Color CARD_BG = Color.WHITE;
    private static final Color BORDER_COLOR = new Color(224, 231, 240);
    private static final Color NAVY = new Color(15, 31, 56);
    private static final Color MUTED = new Color(100, 116, 139);

    private static final Color[] BAR_COLORS = {
        new Color(37, 99, 235),
        new Color(13, 148, 136),
        new Color(139, 92, 246),
        new Color(245, 158, 11),
        new Color(79, 70, 229)
    };

    private JLabel totalBooksValue;
    private JLabel totalMembersValue;
    private JLabel issuedBooksValue;

    private JPanel categoriesListPanel;

    private JLabel overviewCategoriesValue;
    private JLabel overviewStudentsValue;
    private JLabel overviewOverdueValue;
    private JLabel overviewFinesValue;
    private JLabel updatedLabel;

    public ReportGui() {

        setLayout(new BorderLayout(0, 14));
        setBackground(BG_COLOR);
        setBorder(new EmptyBorder(18, 22, 14, 22));

        add(createHeader(), BorderLayout.NORTH);
        add(createBody(), BorderLayout.CENTER);
        add(createFooter(), BorderLayout.SOUTH);

        refreshReport();
    }

    private JPanel createHeader() {

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JLabel title = new JLabel("Reports");
        title.setFont(new Font("SansSerif", Font.BOLD, 28));
        title.setForeground(NAVY);

        JLabel dateLabel = new JLabel(
                LocalDate.now().format(
                        DateTimeFormatter.ofPattern("EEEE, d MMMM yyyy")
                )
        );

        dateLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        dateLabel.setForeground(MUTED);

        JPanel stack = new JPanel();
        stack.setLayout(new BoxLayout(stack, BoxLayout.Y_AXIS));
        stack.setOpaque(false);

        stack.add(title);
        stack.add(Box.createVerticalStrut(2));
        stack.add(dateLabel);

        header.add(stack, BorderLayout.WEST);

        return header;
    }

    private JPanel createBody() {

        JPanel body = new JPanel(new BorderLayout(0, 16));
        body.setOpaque(false);

        JPanel kpiRow = new JPanel(new GridLayout(1, 3, 16, 0));
        kpiRow.setOpaque(false);

        totalBooksValue = new JLabel("0");
        totalMembersValue = new JLabel("0");
        issuedBooksValue = new JLabel("0");

        kpiRow.add(createKpiCard("Total Books", totalBooksValue, "B"));
        kpiRow.add(createKpiCard("Total Members", totalMembersValue, "M"));
        kpiRow.add(createKpiCard("Issued Books", issuedBooksValue, "I"));

        JPanel lowerGrid = new JPanel(new GridLayout(1, 2, 16, 0));
        lowerGrid.setOpaque(false);

        lowerGrid.add(createCategoriesCard());
        lowerGrid.add(createOverviewCard());

        body.add(kpiRow, BorderLayout.NORTH);
        body.add(lowerGrid, BorderLayout.CENTER);

        return body;
    }

    private JPanel createKpiCard(String label, JLabel valueLabel, String badgeText) {

        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(CARD_BG);

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR, 1, true),
                new EmptyBorder(18, 20, 18, 20)
        ));

        JPanel left = new JPanel();
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.setOpaque(false);

        JLabel title = new JLabel(label);
        title.setFont(new Font("SansSerif", Font.PLAIN, 13));
        title.setForeground(MUTED);

        valueLabel.setFont(new Font("SansSerif", Font.BOLD, 30));
        valueLabel.setForeground(NAVY);

        left.add(title);
        left.add(Box.createVerticalStrut(6));
        left.add(valueLabel);

        JLabel badge = new JLabel(badgeText, SwingConstants.CENTER);
        badge.setPreferredSize(new Dimension(34, 34));
        badge.setFont(new Font("SansSerif", Font.BOLD, 12));
        badge.setForeground(MUTED);
        badge.setBorder(
                BorderFactory.createLineBorder(BORDER_COLOR, 1, true)
        );

        card.add(left, BorderLayout.WEST);
        card.add(badge, BorderLayout.EAST);

        return card;
    }

    private JPanel createCategoriesCard() {

        JPanel card = new JPanel(new BorderLayout(0, 14));
        card.setBackground(CARD_BG);

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR, 1, true),
                new EmptyBorder(20, 22, 20, 22)
        ));

        JLabel heading = new JLabel("Book Categories");
        heading.setFont(new Font("SansSerif", Font.BOLD, 17));
        heading.setForeground(NAVY);

        categoriesListPanel = new JPanel();
        categoriesListPanel.setLayout(
                new BoxLayout(categoriesListPanel, BoxLayout.Y_AXIS)
        );
        categoriesListPanel.setOpaque(false);

        card.add(heading, BorderLayout.NORTH);
        card.add(categoriesListPanel, BorderLayout.CENTER);

        return card;
    }

    private JPanel createOverviewCard() {

        JPanel card = new JPanel(new BorderLayout(0, 14));
        card.setBackground(CARD_BG);

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR, 1, true),
                new EmptyBorder(20, 22, 20, 22)
        ));

        JLabel heading = new JLabel("Library Overview");
        heading.setFont(new Font("SansSerif", Font.BOLD, 17));
        heading.setForeground(NAVY);

        JPanel rows = new JPanel(new GridLayout(4, 1, 0, 10));
        rows.setOpaque(false);

        overviewCategoriesValue = new JLabel("0 Categories");
        overviewStudentsValue = new JLabel("0");
        overviewOverdueValue = new JLabel("0");
        overviewFinesValue = new JLabel("Rs. 0");

        rows.add(createOverviewRow(
                "Total Book Categories", overviewCategoriesValue, "C"
        ));

        rows.add(createOverviewRow(
                "Active Student Members", overviewStudentsValue, "S"
        ));

        rows.add(createOverviewRow(
                "Overdue Books", overviewOverdueValue, "!"
        ));

        rows.add(createOverviewRow(
                "Pending Fines", overviewFinesValue, "Rs"
        ));

        card.add(heading, BorderLayout.NORTH);
        card.add(rows, BorderLayout.CENTER);

        return card;
    }

    private JPanel createOverviewRow(
            String label, JLabel valueLabel, String iconText) {

        JPanel row = new JPanel(new BorderLayout(12, 0));
        row.setBackground(new Color(248, 250, 252));

        row.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        new Color(235, 240, 246), 1, true
                ),
                new EmptyBorder(10, 14, 10, 14)
        ));

        JLabel icon = new JLabel(iconText, SwingConstants.CENTER);
        icon.setPreferredSize(new Dimension(28, 28));
        icon.setFont(new Font("SansSerif", Font.BOLD, 12));
        icon.setForeground(new Color(37, 99, 235));

        icon.setBorder(BorderFactory.createLineBorder(
                new Color(219, 234, 254), 1, true
        ));

        JPanel textStack = new JPanel();
        textStack.setLayout(new BoxLayout(textStack, BoxLayout.Y_AXIS));
        textStack.setOpaque(false);

        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lbl.setForeground(MUTED);

        valueLabel.setFont(new Font("SansSerif", Font.BOLD, 15));
        valueLabel.setForeground(NAVY);

        textStack.add(lbl);
        textStack.add(Box.createVerticalStrut(2));
        textStack.add(valueLabel);

        row.add(icon, BorderLayout.WEST);
        row.add(textStack, BorderLayout.CENTER);

        return row;
    }

    private JPanel createFooter() {

        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);

        updatedLabel = new JLabel(
                "Report updated: " + formatDisplayDate(LocalDate.now())
        );

        updatedLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        updatedLabel.setForeground(MUTED);

        footer.add(updatedLabel, BorderLayout.WEST);

        return footer;
    }

    private String formatDisplayDate(LocalDate date) {

        return date.format(
                DateTimeFormatter.ofPattern("d MMMM yyyy")
        );
    }

    public void refreshReport() {

        int totalBooks = 0;
        int totalMembers = 0;
        int studentMembers = 0;
        int issuedBooks = 0;
        int overdueBooks = 0;
        int pendingFines = 0;

        String categories[] = new String[200];
        int categoryCounts[] = new int[200];

        int categoryTotal = 0;

        File booksFile = new File("books.txt");

        try {

            if (booksFile.exists()) {

                Scanner input = new Scanner(booksFile);

                while (input.hasNextLine()) {

                    String data[] = input.nextLine().split("\\|", -1);

                    if (data.length == 6) {

                        int quantity = Integer.parseInt(data[4]);

                        totalBooks += quantity;

                        String category = data[3].trim();

                        if (category.isEmpty()) {
                            category = "Uncategorized";
                        }

                        int index = -1;

                        for (int i = 0; i < categoryTotal; i++) {

                            if (categories[i].equalsIgnoreCase(category)) {
                                index = i;
                                break;
                            }
                        }

                        if (index == -1 && categoryTotal < 200) {

                            categories[categoryTotal] = category;
                            categoryCounts[categoryTotal] = quantity;

                            categoryTotal++;
                        }
                        else if (index != -1) {

                            categoryCounts[index] += quantity;
                        }
                    }
                }

                input.close();
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error reading books file.");
        }

        File membersFile = new File("members.txt");

        try {

            if (membersFile.exists()) {

                Scanner input = new Scanner(membersFile);

                while (input.hasNextLine()) {

                    String data[] = input.nextLine().split("\\|", -1);

                    if (data.length == 6) {

                        totalMembers++;

                        LocalDate startDate = LocalDate.parse(data[4]);
                        LocalDate endDate = LocalDate.parse(data[5]);

                        if (!LocalDate.now().isBefore(startDate)
                                && !LocalDate.now().isAfter(endDate)) {

                            studentMembers++;
                        }
                    }
                }

                input.close();
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error reading members file.");
        }

        File issuesFile = new File("issues.txt");

        try {

            if (issuesFile.exists()) {

                Scanner input = new Scanner(issuesFile);

                while (input.hasNextLine()) {

                    String data[] = input.nextLine().split("\\|", -1);

                    if (data.length == 7
                            && data[6].equals("Issued")
                            && data[5].trim().isEmpty()) {

                        issuedBooks++;

                        try {

                            LocalDate dueDate = LocalDate.parse(data[4]);

                            if (dueDate.isBefore(LocalDate.now())) {
                                overdueBooks++;
                            }

                        } catch (Exception e) {
                        }
                    }
                }

                input.close();
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error reading issues file.");
        }

        File finesFile = new File("fines.txt");

        try {

            if (finesFile.exists()) {

                Scanner input = new Scanner(finesFile);

                while (input.hasNextLine()) {

                    String data[] = input.nextLine().split("\\|", -1);

                    if (data.length == 8
                            && data[7].equalsIgnoreCase("Pending")) {

                        pendingFines += Integer.parseInt(data[6]);
                    }
                }

                input.close();
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error reading fines file.");
        }

        totalBooksValue.setText(String.valueOf(totalBooks));
        totalMembersValue.setText(String.valueOf(totalMembers));
        issuedBooksValue.setText(String.valueOf(issuedBooks));

        overviewCategoriesValue.setText(categoryTotal + " Categories");
        overviewStudentsValue.setText(String.valueOf(studentMembers));
        overviewOverdueValue.setText(String.valueOf(overdueBooks));
        overviewFinesValue.setText("Rs. " + pendingFines);

        renderCategoryBars(categories, categoryCounts, categoryTotal);

        updatedLabel.setText(
                "Report updated: " + formatDisplayDate(LocalDate.now())
        );
    }

    private void renderCategoryBars(
            String categories[], int counts[], int total) {

        categoriesListPanel.removeAll();

        for (int i = 0; i < total - 1; i++) {

            for (int j = 0; j < total - i - 1; j++) {

                if (counts[j] < counts[j + 1]) {

                    int tempCount = counts[j];
                    counts[j] = counts[j + 1];
                    counts[j + 1] = tempCount;

                    String tempCategory = categories[j];
                    categories[j] = categories[j + 1];
                    categories[j + 1] = tempCategory;
                }
            }
        }

        int maxValue = 1;

        for (int i = 0; i < total; i++) {

            if (counts[i] > maxValue) {
                maxValue = counts[i];
            }
        }

        if (total == 0) {

            JLabel empty = new JLabel("No book categories found in books.txt");
            empty.setFont(new Font("SansSerif", Font.PLAIN, 13));
            empty.setForeground(MUTED);

            categoriesListPanel.add(empty);
        }
        else {

            int limit = Math.min(5, total);

            for (int i = 0; i < limit; i++) {

                categoriesListPanel.add(
                        createCategoryBarItem(
                                categories[i],
                                counts[i],
                                maxValue,
                                BAR_COLORS[i % BAR_COLORS.length]
                        )
                );

                if (i < limit - 1) {
                    categoriesListPanel.add(Box.createVerticalStrut(12));
                }
            }
        }

        categoriesListPanel.revalidate();
        categoriesListPanel.repaint();
    }

    private JPanel createCategoryBarItem(
            String name, int count, int maxValue, Color color) {

        JPanel item = new JPanel();
        item.setLayout(new BoxLayout(item, BoxLayout.Y_AXIS));
        item.setOpaque(false);

        JLabel nameLabel = new JLabel(name);
        nameLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        nameLabel.setForeground(NAVY);

        JProgressBar bar = new JProgressBar(0, maxValue);

        bar.setValue(count);
        bar.setStringPainted(true);
        bar.setString(String.valueOf(count));
        bar.setForeground(color);
        bar.setBackground(new Color(226, 232, 240));
        bar.setBorderPainted(false);
        bar.setPreferredSize(new Dimension(0, 22));
        bar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 22));
        bar.setFont(new Font("SansSerif", Font.BOLD, 11));

        item.add(nameLabel);
        item.add(Box.createVerticalStrut(4));
        item.add(bar);

        return item;
    }

    public void showBooksReport() {
        refreshReport();
    }

    public void showMembersReport() {
        refreshReport();
    }

    public void showIssuedReport() {
        refreshReport();
    }

    public void showOverdueReport() {
        refreshReport();
    }

    public void clearReport() {
        refreshReport();
    }
}
