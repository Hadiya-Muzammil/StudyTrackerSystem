import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class ReportPage extends JFrame {

    String userid;

    public ReportPage(String userid) {

        this.userid = userid;

        setTitle("Monthly Report");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLayout(null);

        Color bgColor = new Color(25, 25, 40);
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

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT SUM(hours), MAX(monthly_goal) FROM records WHERE userid=? AND MONTH(date)=MONTH(CURDATE())";

            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, userid);

            ResultSet rs = pst.executeQuery();

            int total = 0;
            int goal = 0;

            if (rs.next()) {
                total = rs.getInt(1);
                goal = rs.getInt(2);
            }

            // DISPLAY RESULT
            JLabel totalLabel = new JLabel("Total Hours: " + total);
            totalLabel.setBounds(550, 250, 300, 30);
            totalLabel.setForeground(textColor);
            totalLabel.setFont(new Font("Arial", Font.BOLD, 20));
            add(totalLabel);

            JLabel goalLabel = new JLabel("Goal: " + goal);
            goalLabel.setBounds(550, 300, 300, 30);
            goalLabel.setForeground(textColor);
            goalLabel.setFont(new Font("Arial", Font.BOLD, 20));
            add(goalLabel);

            String statusText;
            Color statusColor;

            if (goal == 0) {
                statusText = "No Data Available";
                statusColor = Color.YELLOW;
            }
            else if (total >= goal) {
                statusText = "Good Job 👍";
                statusColor = Color.GREEN;
            }
            else {
                statusText = "Needs Improvement";
                statusColor = Color.RED;
            }

            JLabel statusLabel = new JLabel(statusText);
            statusLabel.setBounds(550, 350, 400, 40);
            statusLabel.setForeground(statusColor);
            statusLabel.setFont(new Font("Arial", Font.BOLD, 22));
            add(statusLabel);

        } catch (Exception ex) {
            System.out.println(ex);
        }

        setVisible(true);
    }
}
