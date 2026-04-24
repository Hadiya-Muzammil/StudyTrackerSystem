import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class HomePage extends JFrame implements ActionListener {

    String userid;

    JButton addBtn, updateBtn, deleteBtn, reportBtn, notesBtn, helpBtn, logoutBtn;

    public HomePage(String userid) {

        this.userid = userid;

        setTitle("Home - Study Tracker System");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(null);

        Color bgColor = new Color(25, 25, 40);
        Color btnColor = new Color(70, 130, 180);
        Color textColor = Color.WHITE;

        getContentPane().setBackground(bgColor);

        // ===== HEADER =====
        JLabel title = new JLabel("STUDY TRACKER SYSTEM");
        title.setBounds(380, 50, 600, 50);
        title.setFont(new Font("Arial", Font.BOLD, 40));
        title.setForeground(Color.CYAN);
        add(title);

        JLabel subtitle = new JLabel("Track • Learn • Improve");
        subtitle.setBounds(530, 100, 400, 30);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 20));
        subtitle.setForeground(textColor);
        add(subtitle);

        JLabel line = new JLabel("---------------------------------------------------------------------");
        line.setBounds(490, 130, 800, 30);
        line.setForeground(Color.GRAY);
        add(line);

        // ===== WELCOME TEXT =====
        JLabel welcome = new JLabel("Welcome, " + userid);
        welcome.setBounds(560, 180, 300, 30);
        welcome.setForeground(Color.ORANGE);
        welcome.setFont(new Font("Arial", Font.BOLD, 20));
        add(welcome);

        // ===== BUTTONS (CENTERED STACK) =====

        int x = 550;
        int y = 240;
        int width = 250;
        int height = 40;
        int gap = 60;

        addBtn = createButton("Add Record", x, y, width, height, btnColor);
        updateBtn = createButton("Update Record", x, y + gap, width, height, btnColor);
        deleteBtn = createButton("Delete Record", x, y + gap * 2, width, height, btnColor);
        reportBtn = createButton("View Report", x, y + gap * 3, width, height, btnColor);
        notesBtn = createButton("Notes", x, y + gap * 4, width, height, btnColor);
        helpBtn = createButton("Help", x, y + gap * 5, width, height, btnColor);
        logoutBtn = createButton("Logout", x, y + gap * 6, width, height, Color.RED);

        add(addBtn);
        add(updateBtn);
        add(deleteBtn);
        add(reportBtn);
        add(notesBtn);
        add(helpBtn);
        add(logoutBtn);

        setVisible(true);
    }

    // ===== BUTTON CREATOR METHOD (IMPORTANT FOR VIVA) =====
    private JButton createButton(String text, int x, int y, int w, int h, Color color) {
        JButton btn = new JButton(text);
        btn.setBounds(x, y, w, h);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.addActionListener(this);
        return btn;
    }

    // ===== BUTTON ACTIONS =====
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == addBtn) {
            new AddRecord(userid);
        }

        if (e.getSource() == updateBtn) {
            new AddRecord(userid);
        }

        if (e.getSource() == deleteBtn) {
            new DeleteRecord(userid);
        }

        if (e.getSource() == reportBtn) {
            new ReportPage(userid);
        }

        if (e.getSource() == notesBtn) {
            new NotesPage(userid);
        }

        if (e.getSource() == helpBtn) {
            new HelpPage();
        }

        if (e.getSource() == logoutBtn) {
            new LoginSignUp();
            dispose();
        }
    }
}
