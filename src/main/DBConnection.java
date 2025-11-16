package main;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    private static Connection connection = null;

    public static Connection getConnection() {
        if (connection == null) {
            try {
                // Load MySQL JDBC Driver
                Class.forName("com.mysql.cj.jdbc.Driver");

                // Connection details
                String url = "jdbc:mysql://localhost:3306/library";
                String user = "root";            // change if needed
                String password = "yourpassword"; // replace with your MySQL password

                // Connect
                connection = DriverManager.getConnection(url, user, password);
                System.out.println("✅ Connected to database successfully!");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return connection;
    }
}
