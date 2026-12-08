import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class UCUCUCBANK {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String SQL1 = "update my_bank set salary=salary-? where user_id=? and password=?";
        String SQL2 = "update my_bank set salary=salary+? where user_id=?";

        String driver = "com.mysql.cj.jdbc.Driver";
        String url = "jdbc:mysql://localhost:3306/sqlcourse";
        String dbUser = "root";
        String dbPassword = "Nagesh@1379";

        

        Connection connection = null;
        PreparedStatement debitStatement = null;
        PreparedStatement creditStatement = null;

        try {
            Class.forName(driver);
            connection = DriverManager.getConnection(url, dbUser, dbPassword);
            connection.setAutoCommit(false);

            debitStatement = connection.prepareStatement(SQL1);
            creditStatement = connection.prepareStatement(SQL2);

            System.out.print("Enter user id: ");
        int userId = scanner.nextInt();
        scanner.nextLine(); // consume newline

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        

        System.out.print("Enter beneficiary user id: ");
        int beneficiaryId = scanner.nextInt();
        scanner.nextLine(); // consume newline

        System.out.print("Enter amount to withdraw: ");
        double withdrawAmount = scanner.nextDouble();
        scanner.nextLine(); // consume newline

        System.out.print("Enter amount to deposit: ");
        double depositAmount = scanner.nextDouble();
        scanner.nextLine(); // consume newline

            debitStatement.setDouble(1, withdrawAmount);
            debitStatement.setInt(2, userId);
            debitStatement.setString(3, password);

            creditStatement.setDouble(1, depositAmount);
            creditStatement.setInt(2, beneficiaryId);

            int debitedRows = debitStatement.executeUpdate();
            int creditedRows = creditStatement.executeUpdate();

            connection.commit();

            System.out.println("Debit rows updated: " + debitedRows);
            System.out.println("Credit rows updated: " + creditedRows);
            System.out.println("Transaction completed successfully.");
        } catch (ClassNotFoundException | SQLException ex) {
            if (connection != null) {
                try {
                    connection.rollback();
                } catch (SQLException rollbackEx) {
                    System.err.println("Failed to rollback: " + rollbackEx.getMessage());
                }
            }
            System.err.println("Database operation failed: " + ex.getMessage());
        } finally {
            if (creditStatement != null) {
                try {
                    creditStatement.close();
                } catch (SQLException ignore) {
                    // nothing to do
                }
            }
            if (debitStatement != null) {
                try {
                    debitStatement.close();
                } catch (SQLException ignore) {
                    // nothing to do
                }
            }
            if (connection != null) {
                try {
                    connection.setAutoCommit(true);
                    connection.close();
                } catch (SQLException ignore) {
                    // nothing to do
                }
            }
            scanner.close();
        }
    }
}

