import java.sql.*;
import java.sql.*;

public class TestJDBC {
    public static void main(String[] args) {
        try {
            // 1. Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Connect to MySQL
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student",
                "root",
                "Nagesh@1379"   // <-- Replace with your MySQL password
            );

            System.out.println("Connected Successfully!");

            // 3. Create Statement
            Statement stmt = con.createStatement();

            // 4. Execute Query
            ResultSet rs = stmt.executeQuery("SELECT * FROM students");

            // 5. Print Results
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " : " + rs.getString("name"));
            }

            // 6. Close
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    
    }
}

