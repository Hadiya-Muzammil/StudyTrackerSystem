import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.URI;

public class HelpPage extends JFrame implements ActionListener {

    JTextField topicField;
    JButton searchBtn, backBtn;
    JLabel youtubeLabel, googleLabel;

    public HelpPage() {

        setTitle("Help");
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
        subtitle.setBounds(520, 100, 400, 30);
        subtitle.setForeground(textColor);
        add(subtitle);

        JLabel line = new JLabel("--------------------------------------------");
        line.setBounds(500, 130, 400, 30);
        line.setForeground(Color.GRAY);
        add(line);

        // INPUT
        JLabel topicLabel = new JLabel("Enter Topic:");
        topicLabel.setBounds(450, 250, 150, 30);
        topicLabel.setForeground(textColor);
        add(topicLabel);

        topicField = new JTextField();
        topicField.setBounds(600, 250, 250, 30);
        add(topicField);

        // BUTTON
        searchBtn = new JButton("Search Help");
        searchBtn.setBounds(550, 320, 150, 40);
        searchBtn.setBackground(btnColor);
        searchBtn.setForeground(Color.WHITE);
        searchBtn.addActionListener(this);
        add(searchBtn);

        // LINKS (Clickable)
        youtubeLabel = new JLabel();
        youtubeLabel.setBounds(450, 400, 600, 30);
        youtubeLabel.setForeground(Color.CYAN);
        youtubeLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        add(youtubeLabel);

        googleLabel = new JLabel();
        googleLabel.setBounds(450, 450, 600, 30);
        googleLabel.setForeground(Color.CYAN);
        googleLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        add(googleLabel);

        // BACK
        backBtn = new JButton("Back");
        backBtn.setBounds(550, 520, 120, 40);
        backBtn.setBackground(Color.RED);
        backBtn.setForeground(Color.WHITE);
        backBtn.addActionListener(this);
        add(backBtn);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == searchBtn) {

            String topic = topicField.getText().trim();
            String query = topic.replace(" ", "+");

            String youtubeLink = "https://www.youtube.com/results?search_query=" + query;
            String googleLink = "https://www.google.com/search?q=" + query;

            youtubeLabel.setText("YouTube: " + youtubeLink);
            googleLabel.setText("Google: " + googleLink);

            // CLICK EVENTS
            youtubeLabel.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    openLink(youtubeLink);
                }
            });

            googleLabel.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    openLink(googleLink);
                }
            });
        }

        if (e.getSource() == backBtn) {
            new HomePage("User"); // optional: pass userid if needed
            dispose();
        }
    }

    // METHOD TO OPEN LINKS
    private void openLink(String url) {
        try {
            Desktop.getDesktop().browse(new URI(url));
        } catch (Exception ex) {
            System.out.println(ex);
        }
    }
}