import java.math.BigDecimal;
import java.util.Scanner;

public class grocery extends ProductMenu {
    public grocery(Scanner sc, PurchaseDAO dao) {
        super(sc, dao);
    }

    public void gro() {
        while (true) {
            System.out.println("\n----- GROCERY ITEMS -----");
            System.out.println("1. Rice (₹60/kg)");
            System.out.println("2. Wheat (₹50/kg)");
            System.out.println("3. Sugar (₹45/kg)");
            System.out.println("4. Salt (₹20/kg)");
            System.out.println("5. Oil (₹120/kg)");
            System.out.println("\n----- PULSES (DAL) -----");
            System.out.println("6. Toor Dal (₹140/kg)");
            System.out.println("7. Moong Dal (₹130/kg)");
            System.out.println("8. Chana Dal (₹110/kg)");
            System.out.println("9. Masoor Dal (₹100/kg)");
            System.out.println("10. Urad Dal (₹150/kg)");
            System.out.println("\n----- DAILY ESSENTIALS -----");
            System.out.println("11. Tea Powder (₹250/kg)");
            System.out.println("12. Coffee Powder (₹300/kg)");
            System.out.println("13. Milk (₹60/litre)");
            System.out.println("14. Exit Grocery");

            int choice = readInt("Select item: ");
            if (choice == 14) return;

            String[] names = {"Rice", "Wheat", "Sugar", "Salt", "Oil", "Toor Dal",
                    "Moong Dal", "Chana Dal", "Masoor Dal", "Urad Dal",
                    "Tea Powder", "Coffee Powder", "Milk"};
            String[] prices = {"60", "50", "45", "20", "120", "140", "130",
                    "110", "100", "150", "250", "300", "60"};

            if (choice < 1 || choice > names.length) {
                System.out.println("Invalid item selected.");
                continue;
            }
            int quantity = readInt("Enter quantity: ");
            addItem("Grocery", names[choice - 1], quantity,
                    new BigDecimal(prices[choice - 1]));
        }
    }
}
