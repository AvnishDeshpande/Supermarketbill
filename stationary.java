import java.math.BigDecimal;
import java.util.Scanner;

public class stationary extends ProductMenu {
    public stationary(Scanner sc, PurchaseDAO dao) {
        super(sc, dao);
    }

    public void stat() {
        String[] names = {"Long Notebooks", "Short Notebooks", "Pencils", "Pen",
                "Crayons", "Poster Colors", "Diaries", "Sharpener", "Eraser",
                "Highlighters", "Staplers", "Glue", "Craft Paper", "Sticky Notes"};
        String[] prices = {"40", "30", "5", "10", "70", "140", "50", "5",
                "5", "20", "60", "10", "7", "30"};

        while (true) {
            System.out.println("\n----- STATIONERY -----");
            for (int i = 0; i < names.length; i++) {
                System.out.println((i + 1) + ". " + names[i] + " (₹" + prices[i] + ")");
            }
            System.out.println("15. Exit Stationery");

            int choice = readInt("Select item: ");
            if (choice == 15) return;
            if (choice < 1 || choice > names.length) {
                System.out.println("Invalid item selection.");
                continue;
            }
            int quantity = readInt("Enter quantity: ");
            addItem("Stationery", names[choice - 1], quantity,
                    new BigDecimal(prices[choice - 1]));
        }
    }
}
