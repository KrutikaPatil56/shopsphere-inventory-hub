import java.math.BigDecimal;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** Console menu: handles input and output only. */
public class Main {
    private static final BigDecimal MAX_PRICE = new BigDecimal("10000000");

    private final Scanner scanner = new Scanner(System.in);
    private final Inventory inventory = new Inventory();

    public static void main(String[] args) {
        new Main().run();
    }

    private void run() {
        System.out.println("=== ShopSphere Inventory ===");
        try {
            boolean running = true;
            while (running) {
                printMenu();
                String choice = readLine("Choose an option: ");
                try {
                    switch (choice) {
                        case "1" -> addProduct();
                        case "2" -> printProducts(inventory.listProducts(), "No products yet.");
                        case "3" -> changeStock(true);
                        case "4" -> changeStock(false);
                        case "5" -> running = false;
                        case "6" -> showLowStock();
                        default -> System.out.println("Invalid option. Enter a number from 1 to 6.");
                    }
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        } catch (NoSuchElementException e) {
            System.out.println(); // input stream closed (Ctrl+D / Ctrl+Z)
        }
        System.out.println("Goodbye!");
    }

    private void printMenu() {
        System.out.println();
        System.out.println("1) Add product");
        System.out.println("2) List products");
        System.out.println("3) Increase stock");
        System.out.println("4) Decrease stock");
        System.out.println("5) Exit");
        System.out.println("6) Low stock alert");
    }

    private void addProduct() {
        int id = readInt("Product ID: ");
        if (inventory.findById(id) != null) {
            System.out.println("Error: A product with ID " + id + " already exists.");
            return;
        }
        String name = readLine("Name: ");
        BigDecimal price = readPrice("Price: ");
        int stock = readInt("Initial stock: ");
        inventory.addProduct(new Product(id, name, price, stock));
        System.out.println("Product added successfully.");
    }

    private void changeStock(boolean increase) {
        Product product = inventory.findById(readInt("Product ID: "));
        if (product == null) {
            System.out.println("Error: Product not found.");
            return;
        }
        int amount = readInt("Amount: ");
        if (increase) {
            product.increaseStock(amount);
        } else {
            product.decreaseStock(amount);
        }
        System.out.println("Stock updated. " + product.getName() + " now has "
                + product.getStockQuantity() + " in stock.");
    }

    private void showLowStock() {
        int threshold = readInt("Show products with stock below: ");
        printProducts(inventory.lowStockAlert(threshold), "No products are low on stock.");
    }

    private void printProducts(List<Product> products, String emptyMessage) {
        if (products.isEmpty()) {
            System.out.println(emptyMessage);
            return;
        }
        System.out.println(String.format("%-6s %-25s %12s %8s", "ID", "Name", "Price", "Stock"));
        System.out.println("-".repeat(54));
        for (Product product : products) {
            System.out.println(product);
        }
    }

    private String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    /** Re-prompts until a whole number is entered. */
    private int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readLine(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    /** Re-prompts until a price from 0 to MAX_PRICE with at most 2 decimals is entered. */
    private BigDecimal readPrice(String prompt) {
        while (true) {
            try {
                BigDecimal price = new BigDecimal(readLine(prompt));
                if (price.signum() >= 0 && price.compareTo(MAX_PRICE) <= 0 && price.scale() <= 2) {
                    return price;
                }
            } catch (NumberFormatException e) {
                // fall through to the message below
            }
            System.out.println("Enter a price from 0 to " + MAX_PRICE + " with up to 2 decimals.");
        }
    }
}
