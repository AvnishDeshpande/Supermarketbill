import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PurchaseDAO {
    public void savePurchase(String category, String productName, int quantity,
                             BigDecimal unitPrice, BigDecimal totalPrice) {
        String sql = """
                INSERT INTO purchase_items
                    (category, product_name, quantity, unit_price, total_price)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, category);
            statement.setString(2, productName);
            statement.setInt(3, quantity);
            statement.setBigDecimal(4, unitPrice);
            statement.setBigDecimal(5, totalPrice);
            statement.executeUpdate();
            System.out.println("Saved to MySQL successfully.");
        } catch (SQLException e) {
            System.out.println("Could not save purchase to MySQL: " + e.getMessage());
            System.out.println("Check that MySQL is running, the database exists, and DBConnection credentials are correct.");
        }
    }

    public void showPurchaseHistory() {
        String sql = """
                SELECT id, category, product_name, quantity, unit_price,
                       total_price, purchased_at
                FROM purchase_items
                ORDER BY id DESC
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            System.out.println("\n================ PURCHASE HISTORY ================");
            System.out.printf("%-5s %-18s %-25s %-8s %-12s %-12s %-22s%n",
                    "ID", "Category", "Product", "Qty", "Unit Price", "Total", "Purchased At");
            boolean found = false;
            while (result.next()) {
                found = true;
                System.out.printf("%-5d %-18s %-25s %-8d ₹%-11s ₹%-11s %-22s%n",
                        result.getInt("id"),
                        result.getString("category"),
                        result.getString("product_name"),
                        result.getInt("quantity"),
                        result.getBigDecimal("unit_price"),
                        result.getBigDecimal("total_price"),
                        result.getTimestamp("purchased_at"));
            }
            if (!found) {
                System.out.println("No purchase records found.");
            }
            System.out.println("===================================================");
        } catch (SQLException e) {
            System.out.println("Could not read purchase history: " + e.getMessage());
            System.out.println("Check MySQL setup and DBConnection credentials.");
        }
    }
}
