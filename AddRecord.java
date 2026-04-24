import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AddRecord extends JFrame implements ActionListener {

    String userid;
    JTextField idField, hoursField, subjectField;
    JButton updateBtn, backBtn;

    public AddRecord(String userid) {

        this.userid = userid;

        setTitle("Update Record");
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

        JLabel subjectLabel = new JLabel("Subject:");
        subjectLabel.setBounds(500, 250, 150, 30);
        subjectLabel.setForeground(Color.WHITE);
        add(subjectLabel);

        subjectField = new JTextField();
        subjectField.setBounds(650, 250, 200, 30);
        add(subjectField);

        // FORM
        JLabel idLabel = new JLabel("Record ID:");
        idLabel.setBounds(500, 300, 150, 30);
        idLabel.setForeground(textColor);
        add(idLabel);

        idField = new JTextField();
        idField.setBounds(650, 300, 200, 30);
        add(idField);

        JLabel hoursLabel = new JLabel("New Hours:");
        hoursLabel.setBounds(500, 350, 150, 30);
        hoursLabel.setForeground(textColor);
        add(hoursLabel);

        hoursField = new JTextField();
        hoursField.setBounds(650, 350, 200, 30);
        add(hoursField);

        // BUTTONS
        updateBtn = new JButton("Update");
        updateBtn.setBounds(520, 450, 120, 40);
        updateBtn.setBackground(btnColor);
        updateBtn.setForeground(Color.WHITE);
        updateBtn.addActionListener(this);
        add(updateBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(700, 450, 120, 40);
        backBtn.setBackground(Color.RED);
        backBtn.setForeground(Color.WHITE);
        backBtn.addActionListener(this);
        add(backBtn);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == updateBtn) {

            int id = Integer.parseInt(idField.getText());
            int hours = Integer.parseInt(hoursField.getText());

            try {
                Connection con = DBConnection.getConnection();

                String query = "UPDATE records SET hours=? WHERE id=? AND userid=?";
                PreparedStatement pst = con.prepareStatement(query);

                pst.setInt(1, hours);
                pst.setInt(2, id);
                pst.setString(3, userid);

                int rows = pst.executeUpdate();

                if (rows > 0)
                    JOptionPane.showMessageDialog(this, "Updated Successfully!");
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