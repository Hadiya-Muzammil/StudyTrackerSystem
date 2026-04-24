import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        Connection con = null;

        try {
            // Load Driver (optional in newer versions, but good for viva)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connection URL
            String url = "jdbc:mysql://localhost:3306/studytrackersystem";

            String user = "root";
            String password = "root@hon138";

            con = DriverManager.getConnection(url, user, password);

        } catch (Exception e) {
            System.out.println("Database Connection Error: " + e);
        }

        return con;
    }
}
