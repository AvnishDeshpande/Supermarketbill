import java.math.BigDecimal;
import java.util.Scanner;

public class combos extends ProductMenu {
    public combos(Scanner sc, PurchaseDAO dao) {
        super(sc, dao);
    }

    public void combo() {
        String[] names = {"Bread/Butter", "Maggie/Sauce", "Wafers/Biscuits",
                "Pasta/Noodles", "Chiwda/Bakarwadi", "ColdDrinks/Fruit Juice",
                "Wheat/Rice", "ToorDal/Rice", "Basmati Rice/Soya Chunks",
                "Moong Dal/Rice", "Notebook/Pen", "Pencil/Eraser",
                "Geometry Box/Long Scale", "Sketch Pens/Drawing Book", "Stapler/White Paper"};
        String[] prices = {"70", "90", "50", "80", "150", "100", "400", "350",
                "300", "200", "60", "20", "165", "105", "75"};

        while (true) {
            System.out.println("\n----- COMBOS -----");
            System.out.println("--- PACKAGED FOOD & BEVERAGES ---");
            for (int i = 0; i < 6; i++) printCombo(i, names, prices);
            System.out.println("--- GRAINS & PULSES ---");
            for (int i = 6; i < 10; i++) printCombo(i, names, prices);
            System.out.println("--- STATIONERY ---");
            for (int i = 10; i < 15; i++) printCombo(i, names, prices);
            System.out.println("16. Exit Combos");

            int choice = readInt("Select combo: ");
            if (choice == 16) return;
            if (choice < 1 || choice > names.length) {
                System.out.println("Invalid combo selected.");
                continue;
            }
            int quantity = readInt("Enter quantity: ");
            addItem("Combo", names[choice - 1], quantity,
                    new BigDecimal(prices[choice - 1]));
        }
    }

    private void printCombo(int index, String[] names, String[] prices) {
        System.out.println((index + 1) + ". " + names[index] + " (₹" + prices[index] + ")");
    }
}
