/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Library_Management;

import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import javax.swing.*;
/**
 *
 * @author Admin
 */
public class DashBoard extends JFrame implements ActionListener {

    JPanel left, right;
    CardLayout cl = new CardLayout();

    RoundedButton selectedButton;

    Color sidebarColor = new Color(15, 25, 45);
    Color blueColor = new Color(39, 91, 220);
    Color backgroundColor = new Color(246, 248, 252);

    public DashBoard() {

        setTitle("Mufti Mahmood Library - Library Management System");
        setSize(1200, 750);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        IssueBooks issueBooks = new IssueBooks();

        left = new JPanel(new BorderLayout());
        left.setPreferredSize(new Dimension(245, 0));
        left.setBackground(sidebarColor);

        JPanel logoPanel = createLogoPanel();

        JPanel nav = new JPanel();
        nav.setLayout(new BoxLayout(nav, BoxLayout.Y_AXIS));
        nav.setBackground(sidebarColor);
        nav.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));

        String buttons[] = {
            "Dashboard", "Books", "Members",
            "Issue Books", "Return Books", "Reports", "Fines"
        };

        for (String s : buttons) {

            RoundedButton b = new RoundedButton(s);

            b.setMaximumSize(new Dimension(215, 46));
            b.setMinimumSize(new Dimension(215, 46));
            b.setPreferredSize(new Dimension(215, 46));

            b.setFont(new Font("Arial", Font.PLAIN, 16));
            b.setForeground(new Color(225, 232, 245));
            b.setBackground(sidebarColor);
            b.setAlignmentX(Component.CENTER_ALIGNMENT);

            b.setActionCommand(s);
            b.addActionListener(this);

            nav.add(b);
            nav.add(Box.createVerticalStrut(8));

            if (s.equals("Dashboard")) {
                selectedButton = b;
                b.setBackground(blueColor);
            }
        }

        left.add(logoPanel, BorderLayout.NORTH);
        left.add(nav, BorderLayout.CENTER);

        right = new JPanel(cl);
        right.setBackground(backgroundColor);

        right.add(createDashboard(), "Dashboard");
        right.add(new BooksGUI(issueBooks), "Books");
        right.add(new MembersGUI(), "Members");
        right.add(issueBooks, "Issue Books");
        right.add(new ReturnBooks(issueBooks), "Return Books");
        right.add(new ReportGui(), "Reports");
        right.add(new FinesGUI(), "Fines");

        add(left, BorderLayout.WEST);
        add(right, BorderLayout.CENTER);

        cl.show(right, "Dashboard");

        setVisible(true);
    }

    private JPanel createLogoPanel() {

        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 20));
        panel.setBackground(sidebarColor);

        JLabel logo = new JLabel("▣");
        logo.setFont(new Font("Arial", Font.BOLD, 30));
        logo.setForeground(Color.WHITE);
        logo.setHorizontalAlignment(JLabel.CENTER);
        logo.setOpaque(true);
        logo.setBackground(blueColor);
        logo.setPreferredSize(new Dimension(45, 45));

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setBackground(sidebarColor);

        JLabel name = new JLabel("Mufti Mahmood");
        name.setFont(new Font("Arial", Font.BOLD, 17));
        name.setForeground(Color.WHITE);

        JLabel location = new JLabel("Library • D.I. Khan");
        location.setFont(new Font("Arial", Font.PLAIN, 13));
        location.setForeground(new Color(175, 185, 205));

        textPanel.add(name);
        textPanel.add(Box.createVerticalStrut(4));
        textPanel.add(location);

        panel.add(logo);
        panel.add(textPanel);

        return panel;
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String name = e.getActionCommand();

        showPanel(name);

        if (selectedButton != null) {
            selectedButton.setBackground(sidebarColor);
        }

        selectedButton = (RoundedButton) e.getSource();
        selectedButton.setBackground(blueColor);
    }

    private void showPanel(String name) {

        cl.show(right, name);
    }

    private JPanel createDashboard() {

        JPanel panel = new JPanel(new BorderLayout(0, 15));
        panel.setBackground(backgroundColor);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 15, 30));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(backgroundColor);

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setBackground(backgroundColor);

        JLabel heading = new JLabel("Dashboard");
        heading.setFont(new Font("Arial", Font.BOLD, 29));
        heading.setForeground(new Color(20, 30, 48));

        JLabel date = new JLabel(
                LocalDate.now().format(
                        DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy")
                )
        );

        date.setFont(new Font("Arial", Font.PLAIN, 14));
        date.setForeground(new Color(105, 115, 130));

        titlePanel.add(heading);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(date);

        JPanel adminPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        adminPanel.setBackground(backgroundColor);

        JLabel avatar = new JLabel("AD", JLabel.CENTER);
        avatar.setFont(new Font("Arial", Font.BOLD, 15));
        avatar.setForeground(Color.WHITE);
        avatar.setOpaque(true);
        avatar.setBackground(new Color(20, 35, 60));
        avatar.setPreferredSize(new Dimension(43, 43));

        JPanel adminText = new JPanel();
        adminText.setLayout(new BoxLayout(adminText, BoxLayout.Y_AXIS));
        adminText.setBackground(backgroundColor);

        JLabel adminName = new JLabel("Admin");
        adminName.setFont(new Font("Arial", Font.BOLD, 14));

        JLabel adminRole = new JLabel("Librarian");
        adminRole.setFont(new Font("Arial", Font.PLAIN, 12));
        adminRole.setForeground(Color.GRAY);

        adminText.add(adminName);
        adminText.add(adminRole);

        adminPanel.add(avatar);
        adminPanel.add(adminText);

        topPanel.add(titlePanel, BorderLayout.WEST);
        topPanel.add(adminPanel, BorderLayout.EAST);

        panel.add(topPanel, BorderLayout.NORTH);

        HeroPanel hero = new HeroPanel();

        panel.add(hero, BorderLayout.CENTER);

        JPanel statsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        statsPanel.setBackground(backgroundColor);

        JLabel books = new JLabel("Books in Catalog: " + getTotalBooks());
        JLabel members = new JLabel("Active Members: " + getTotalStudents());
        JLabel issued = new JLabel("Issued Books: " + getIssuedBooks());
        JLabel overdue = new JLabel("Overdue: " + getOverdueBooks());

        JLabel[] stats = {books, members, issued, overdue};

        for (int i = 0; i < stats.length; i++) {

            stats[i].setFont(new Font("Arial", Font.PLAIN, 14));
            stats[i].setForeground(new Color(65, 75, 90));

            statsPanel.add(stats[i]);

            if (i < stats.length - 1) {
                JLabel dot = new JLabel(" • ");
                dot.setFont(new Font("Arial", Font.BOLD, 15));
                dot.setForeground(Color.GRAY);
                statsPanel.add(dot);
            }
        }

        panel.add(statsPanel, BorderLayout.SOUTH);

        return panel;
    }

    private int getTotalStudents() {

        int count = 0;

        try {

            File file = new File("members.txt");

            if (file.exists()) {

                Scanner input = new Scanner(file);

                while (input.hasNextLine()) {

                    if (!input.nextLine().trim().isEmpty()) {
                        count++;
                    }
                }

                input.close();
            }

        } catch (Exception e) {
            return 0;
        }

        return count;
    }

    private int getTotalBooks() {

        int count = 0;

        try {

            File file = new File("books.txt");

            if (file.exists()) {

                Scanner input = new Scanner(file);

                while (input.hasNextLine()) {

                    String[] data = input.nextLine().split("\\|", -1);

                    if (data.length == 6) {

                        count += Integer.parseInt(data[4]);
                    }
                }

                input.close();
            }

        } catch (Exception e) {
            return 0;
        }

        return count;
    }

    private int getIssuedBooks() {

        int count = 0;

        try {

            File file = new File("issues.txt");

            if (file.exists()) {

                Scanner input = new Scanner(file);

                while (input.hasNextLine()) {

                    String[] data = input.nextLine().split("\\|", -1);

                    if (data.length >= 7 && data[5].trim().isEmpty()) {
                        count++;
                    }
                }

                input.close();
            }

        } catch (Exception e) {
            return 0;
        }

        return count;
    }

    private int getOverdueBooks() {

        int count = 0;

        try {

            File file = new File("issues.txt");

            if (file.exists()) {

                Scanner input = new Scanner(file);

                while (input.hasNextLine()) {

                    String[] data = input.nextLine().split("\\|", -1);

                    if (data.length >= 7
                            && data[5].trim().isEmpty()) {

                        LocalDate dueDate = LocalDate.parse(data[4]);

                        if (dueDate.isBefore(LocalDate.now())) {
                            count++;
                        }
                    }
                }

                input.close();
            }

        } catch (Exception e) {
            return 0;
        }

        return count;
    }

    class HeroPanel extends JPanel {

        Image image;

        HeroPanel() {

            setOpaque(false);

            java.net.URL imageURL =
                    getClass().getResource("/Library_Management/Library.jpeg");

            if (imageURL != null) {
                image = new ImageIcon(imageURL).getImage();
            }
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            int w = getWidth();
            int h = getHeight();

            g2.setClip(new java.awt.geom.RoundRectangle2D.Float(
                    0, 0, w, h, 22, 22
            ));

            if (image != null) {

                double scale = Math.max(
                        (double) w / image.getWidth(this),
                        (double) h / image.getHeight(this)
                );

                int imageWidth = (int) (image.getWidth(this) * scale);
                int imageHeight = (int) (image.getHeight(this) * scale);

                int x = (w - imageWidth) / 2;
                int y = (h - imageHeight) / 2;

                g2.drawImage(
                        image, x, y, imageWidth, imageHeight, this
                );

            } else {

                g2.setColor(new Color(220, 225, 235));
                g2.fillRect(0, 0, w, h);
            }

            GradientPaint gradient = new GradientPaint(
                    0, h * 0.45f, new Color(0, 0, 0, 0),
                    0, h, new Color(5, 15, 30, 225)
            );

            g2.setPaint(gradient);
            g2.fillRect(0, 0, w, h);

            g2.setColor(Color.WHITE);
            g2.setFont(new Font("Arial", Font.BOLD, 32));

            g2.drawString(
                    "Welcome to Mufti Mahmood Library",
                    32,
                    h - 62
            );

            g2.setFont(new Font("Arial", Font.PLAIN, 18));
            g2.setColor(new Color(220, 230, 240));

            g2.drawString(
                    "Dera Ismail Khan",
                    32,
                    h - 32
            );

            g2.dispose();
        }
    }

    class RoundedButton extends JButton {

        RoundedButton(String text) {

            super(text);

            setContentAreaFilled(false);
            setOpaque(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setHorizontalAlignment(SwingConstants.LEFT);
            setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 5));
            setCursor(new Cursor(Cursor.HAND_CURSOR));
        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setColor(getBackground());

            g2.fillRoundRect(
                    0, 0, getWidth(), getHeight(), 12, 12
            );

            g2.dispose();

            super.paintComponent(g);
        }

        @Override
        protected void paintBorder(Graphics g) {
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new DashBoard());
    }
}