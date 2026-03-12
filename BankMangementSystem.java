import java.sql.*;

public class BankMangementSystem {
    public static void main(String[] args) {
        // 1. Connection Details
        String url = "jdbc:mysql://127.0.0.1:3306/banks";
        String user = "root";
        String password = "Vandita@2801"; // <--- Put your actual MySQL password here

        try {
            // 2. Connect to Database
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("✅ Connected to the Bank Database!");

            // 3. Simple Query to check a user (Account 1001)
            String query = "SELECT account_number, account_holder, balance FROM accounts WHERE account_number = 1001";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            if (rs.next()) {
                System.out.println("Customer Name: " + rs.getString("account_holder"));
                System.out.println("Account Balance: $" + rs.getDouble("balance"));
            }

            conn.close();
        } catch (Exception e) {
            System.out.println("❌ Database Error: " + e.getMessage());
        }
    }
}