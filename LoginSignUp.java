import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class LoginSignUp extends JFrame implements ActionListener {

    JTextField userField;
    JPasswordField passField;
    JButton loginBtn, signupBtn;

    public LoginSignUp() {

        setTitle("Study Tracker System");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(null);

        Color bgColor = new Color(25, 25, 40);
        Color btnColor = new Color(70, 130, 180);
        Color textColor = Color.WHITE;

        getContentPane().setBackground(bgColor);

        // ===== HEADER =====
        JLabel title = new JLabel("STUDY TRACKER SYSTEM");
        title.setBounds(320, 50, 700, 50);
        title.setFont(new Font("Arial", Font.BOLD, 50));
        title.setForeground(Color.CYAN);
        add(title);

        JLabel subtitle = new JLabel("Track • Learn • Improve");
        subtitle.setBounds(520, 100, 400, 30);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 20));
        subtitle.setForeground(textColor);
        add(subtitle);

        JLabel line = new JLabel("-----------------------------------------------------------------------------------");
        line.setBounds(450, 130, 600, 30);
        line.setForeground(Color.GRAY);
        add(line);

        // ===== LOGIN FORM =====
        JLabel userLabel = new JLabel("User ID:");
        userLabel.setBounds(500, 250, 100, 30);
        userLabel.setForeground(textColor);
        add(userLabel);

        userField = new JTextField();
        userField.setBounds(650, 250, 200, 30);
        add(userField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(500, 300, 100, 30);
        passLabel.setForeground(textColor);
        add(passLabel);

        passField = new JPasswordField();
        passField.setBounds(650, 300, 200, 30);
        add(passField);

        // ===== BUTTONS =====
        loginBtn = new JButton("Login");
        loginBtn.setBounds(520, 380, 120, 40);
        loginBtn.setBackground(btnColor);
        loginBtn.setForeground(Color.WHITE);
        loginBtn.addActionListener(this);
        add(loginBtn);

        signupBtn = new JButton("Signup");
        signupBtn.setBounds(700, 380, 120, 40);
        signupBtn.setBackground(btnColor);
        signupBtn.setForeground(Color.WHITE);
        signupBtn.addActionListener(this);
        add(signupBtn);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String userid = userField.getText();
        String password = new String(passField.getPassword());

        try {
            Connection con = DBConnection.getConnection();

            if (e.getSource() == signupBtn) {
                String query = "INSERT INTO users VALUES (?, ?)";
                PreparedStatement pst = con.prepareStatement(query);
                pst.setString(1, userid);
                pst.setString(2, password);
                pst.executeUpdate();

                JOptionPane.showMessageDialog(this, "Signup Successful!");
            }

            if (e.getSource() == loginBtn) {
                String query = "SELECT * FROM users WHERE userid=? AND password=?";
                PreparedStatement pst = con.prepareStatement(query);
                pst.setString(1, userid);
                pst.setString(2, password);

                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    JOptionPane.showMessageDialog(this, "Login Successful!");

                    // OPEN HOME PAGE
                    new HomePage(userid);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid Credentials!");
                }
            }

        } catch (Exception ex) {
            System.out.println(ex);
        }
    }
}
