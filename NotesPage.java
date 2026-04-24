import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class NotesPage extends JFrame implements ActionListener {

    String userid;
    JTextArea noteArea;
    JButton saveBtn, viewBtn, backBtn;

    public NotesPage(String userid) {

        this.userid = userid;

        setTitle("Notes");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(null);

        Color bgColor = new Color(25, 25, 40);
        Color btnColor = new Color(70, 130, 180);
        Color textColor = Color.WHITE;

        getContentPane().setBackground(bgColor);

        // HEADER
        JLabel title = new JLabel("STUDY TRACKER");
        title.setBounds(500, 50, 500, 50);
        title.setFont(new Font("Arial", Font.BOLD, 40));
        title.setForeground(Color.CYAN);
        add(title);

        JLabel subtitle = new JLabel("Track • Learn • Improve");
        subtitle.setBounds(530, 100, 400, 30);
        subtitle.setForeground(textColor);
        add(subtitle);

        JLabel line = new JLabel("--------------------------------------------");
        line.setBounds(500, 130, 400, 30);
        line.setForeground(Color.GRAY);
        add(line);

        // TEXT AREA
        noteArea = new JTextArea();
        noteArea.setBounds(450, 200, 500, 200);
        noteArea.setFont(new Font("Arial", Font.PLAIN, 16));
        add(noteArea);

        // BUTTONS
        saveBtn = new JButton("Save Note");
        saveBtn.setBounds(450, 450, 150, 40);
        saveBtn.setBackground(btnColor);
        saveBtn.setForeground(Color.WHITE);
        saveBtn.addActionListener(this);
        add(saveBtn);

        viewBtn = new JButton("View Notes");
        viewBtn.setBounds(650, 450, 150, 40);
        viewBtn.setBackground(btnColor);
        viewBtn.setForeground(Color.WHITE);
        viewBtn.addActionListener(this);
        add(viewBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(850, 450, 120, 40);
        backBtn.setBackground(Color.RED);
        backBtn.setForeground(Color.WHITE);
        backBtn.addActionListener(this);
        add(backBtn);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        // SAVE NOTE
        if (e.getSource() == saveBtn) {

            String note = noteArea.getText();

            try {
                Connection con = DBConnection.getConnection();

                String query = "INSERT INTO notes (userid, note) VALUES (?, ?)";
                PreparedStatement pst = con.prepareStatement(query);

                pst.setString(1, userid);
                pst.setString(2, note);

                pst.executeUpdate();

                JOptionPane.showMessageDialog(this, "Note Saved!");
                noteArea.setText("");

            } catch (Exception ex) {
                System.out.println(ex);
            }
        }

        // VIEW NOTES
        if (e.getSource() == viewBtn) {

            try {
                Connection con = DBConnection.getConnection();

                String query = "SELECT note FROM notes WHERE userid=?";
                PreparedStatement pst = con.prepareStatement(query);

                pst.setString(1, userid);

                ResultSet rs = pst.executeQuery();

                String allNotes = "";

                while (rs.next()) {
                    allNotes += rs.getString("note") + "\n----------------\n";
                }

                JOptionPane.showMessageDialog(this, allNotes);

            } catch (Exception ex) {
                System.out.println(ex);
            }
        }

        // BACK
        if (e.getSource() == backBtn) {
            new HomePage(userid);
            dispose();
        }
    }
}
