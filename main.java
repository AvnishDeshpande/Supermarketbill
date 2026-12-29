import java.util.Scanner;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class main {
    public static void main(String[] args) {
        // Ensure currency symbols such as ₹ are printed correctly in UTF-8 terminals.
        System.setOut(new PrintStream(new FileOutputStream(FileDescriptor.out), true, StandardCharsets.UTF_8));
        Scanner sc = new Scanner(System.in);
        PurchaseDAO purchaseDAO = new PurchaseDAO();

        grocery g = new grocery(sc, purchaseDAO);
        personalcare personalCare = new personalcare(sc, purchaseDAO);
        stationary s = new stationary(sc, purchaseDAO);
        combos c = new combos(sc, purchaseDAO);

        while (true) {
            System.out.println("\n===== SUPERMARKET MANAGEMENT SYSTEM =====");
            System.out.println("1. Grocery Items");
            System.out.println("2. Personal Care & Beauty");
            System.out.println("3. Stationery");
            System.out.println("4. Combos");
            System.out.println("5. View Purchase History");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid whole number.");
                sc.next();
                continue;
            }

            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> g.gro();
                case 2 -> personalCare.care();
                case 3 -> s.stat();
                case 4 -> c.combo();
                case 5 -> purchaseDAO.showPurchaseHistory();
                case 6 -> {
                    System.out.println("Thank you for shopping with us!");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice, try again.");
            }
        }
    }
}
