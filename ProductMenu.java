import java.math.BigDecimal;
import java.util.Scanner;

public abstract class ProductMenu {
    protected final Scanner sc;
    protected final PurchaseDAO purchaseDAO;

    protected ProductMenu(Scanner sc, PurchaseDAO purchaseDAO) {
        this.sc = sc;
        this.purchaseDAO = purchaseDAO;
    }

    protected void addItem(String category, String productName, int quantity, BigDecimal price) {
        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return;
        }

        BigDecimal total = price.multiply(BigDecimal.valueOf(quantity));
        System.out.println("\nAdded Item:");
        System.out.println("Product: " + productName);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price per unit: ₹" + price);
        System.out.println("Total Price: ₹" + total);

        purchaseDAO.savePurchase(category, productName, quantity, price, total);
    }

    protected int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextInt()) {
                return sc.nextInt();
            }
            System.out.println("Please enter a valid whole number.");
            sc.next();
        }
    }
}
