import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class DeleteRecord extends JFrame implements ActionListener {

    String userid;
    JTextField idField;
    JButton deleteBtn, backBtn;

    public DeleteRecord(String userid) {

        this.userid = userid;

        setTitle("Delete Record");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(null);

        Color bgColor = new Color(25, 25, 40);
        Color btnColor = new Color(200, 50, 50);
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

        // FORM
        JLabel idLabel = new JLabel("Record ID:");
        idLabel.setBounds(500, 250, 150, 30);
        idLabel.setForeground(textColor);
        add(idLabel);

        idField = new JTextField();
        idField.setBounds(650, 250, 200, 30);
        add(idField);

        // BUTTONS
        deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(520, 350, 120, 40);
        deleteBtn.setBackground(btnColor);
        deleteBtn.setForeground(Color.WHITE);
        deleteBtn.addActionListener(this);
        add(deleteBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(700, 350, 120, 40);
        backBtn.setBackground(Color.GRAY);
        backBtn.setForeground(Color.WHITE);
        backBtn.addActionListener(this);
        add(backBtn);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == deleteBtn) {

            int id = Integer.parseInt(idField.getText());

            try {
                Connection con = DBConnection.getConnection();

                String query = "DELETE FROM records WHERE id=? AND userid=?";
                PreparedStatement pst = con.prepareStatement(query);

                pst.setInt(1, id);
                pst.setString(2, userid);

                int rows = pst.executeUpdate();

                if (rows > 0)
                    JOptionPane.showMessageDialog(this, "Deleted Successfully!");
                else
                    JOptionPane.showMessageDialog(this, "Record Not Found!");

            } catch (Exception ex) {
                System.out.println(ex);
            }
        }

        if (e.getSource() == backBtn) {
            new HomePage(userid);
            dispose();
        }
    }
}
