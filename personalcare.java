import java.math.BigDecimal;
import java.util.Scanner;

public class personalcare extends ProductMenu {
    public personalcare(Scanner sc, PurchaseDAO dao) {
        super(sc, dao);
    }

    public void care() {
        String[] names = {"Soap", "Shampoo", "Hair Oil", "Toothpaste", "Toothbrush",
                "Face Wash", "Moisturizer", "Sunscreen", "Face Cream", "Body Lotion",
                "Lipstick", "Compact Powder", "Kajal", "Foundation", "Perfume", "Deodorant"};
        String[] prices = {"40", "180", "150", "120", "60", "150", "220", "300",
                "250", "200", "350", "280", "180", "450", "600", "220"};

        while (true) {
            System.out.println("\n----- PERSONAL CARE & BEAUTY -----");
            System.out.println("--- GROOMING ---");
            for (int i = 0; i < 5; i++) printProduct(i, names, prices);
            System.out.println("--- SKIN CARE ---");
            for (int i = 5; i < 10; i++) printProduct(i, names, prices);
            System.out.println("--- BEAUTY PRODUCTS ---");
            for (int i = 10; i < 14; i++) printProduct(i, names, prices);
            System.out.println("--- PERFUMES ---");
            for (int i = 14; i < 16; i++) printProduct(i, names, prices);
            System.out.println("17. Exit Personal Care");

            int choice = readInt("Select item: ");
            if (choice == 17) return;
            if (choice < 1 || choice > names.length) {
                System.out.println("Invalid item selected.");
                continue;
            }
            int quantity = readInt("Enter quantity: ");
            addItem("Personal Care", names[choice - 1], quantity,
                    new BigDecimal(prices[choice - 1]));
        }
    }

    private void printProduct(int index, String[] names, String[] prices) {
        System.out.println((index + 1) + ". " + names[index] + " (₹" + prices[index] + ")");
    }
}
