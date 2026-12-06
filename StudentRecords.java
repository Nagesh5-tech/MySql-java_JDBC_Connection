import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class StudentRecords {

    public static void main(String[] args) {
        Connection con = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            Class<?> cls = Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver loaded: " + cls.getName());

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/student_records?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
                    "root",
                    "Nagesh@1379");
            System.out.println("Connection established.");

            stmt = con.createStatement();
            rs = stmt.executeQuery(
                    "SELECT id, full_name, email,department,branch FROM student_records");

            System.out.println("Student records:");
            System.out.printf("%-6s %-25s %-30s %-15s %-15s%n",
                    "ID", "Name", "Email", "department", "branch");

            int count = 0;
            while (rs.next()) {
                count++;
                System.out.printf("%-6d %-25s %-30s %-15s %-15s%n",
                        rs.getLong("id"),
                        rs.getString("full_name"),
                        rs.getString("email"),
                        rs.getString("department"),
                        rs.getString("branch"));
            }

            if (count == 0) {
                System.out.println("No student records found.");
            } else {
                System.out.println("Total records: " + count);
            }
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC driver not found.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (stmt != null) {
                try {
                    stmt.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (con != null) {
                try {
                    con.close();
                    System.out.println("Resources closed.");
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
