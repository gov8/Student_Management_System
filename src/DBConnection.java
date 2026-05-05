package StudentManagement;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    // Database details
    static final String URL = "jdbc:mysql://localhost:3306/studentmanagement";
    static final String USER = "root";
    static final String PASSWORD = "0612";

    public static Connection getConnection() {
        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create connection
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("✅ Database Connected Successfully");
            return conn;

        } catch (Exception e) {
            System.out.println("❌ Connection Failed");
            e.printStackTrace();
            return null;
        }
    }
}