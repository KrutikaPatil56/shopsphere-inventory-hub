import java.math.BigDecimal;

/** A single catalog item. All stock rules live here, so stock can never become invalid. */
public class Product {
    private final int id;
    private final String name;
    private final BigDecimal price;
    private int stockQuantity;

    public Product(int id, String name, BigDecimal price, int stockQuantity) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be a positive number.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        if (price == null || price.signum() < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        if (stockQuantity < 0) {
            throw new IllegalArgumentException("Stock cannot be negative.");
        }
        this.id = id;
        this.name = name.trim();
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public void increaseStock(int amount) {
        requirePositive(amount);
        if (amount > Integer.MAX_VALUE - stockQuantity) {
            throw new IllegalArgumentException("Amount is too large.");
        }
        stockQuantity += amount;
    }

    public void decreaseStock(int amount) {
        requirePositive(amount);
        if (amount > stockQuantity) {
            throw new IllegalArgumentException(
                    "Not enough stock. Available: " + stockQuantity + ", requested: " + amount + ".");
        }
        stockQuantity -= amount;
    }

    private static void requirePositive(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public BigDecimal getPrice() { return price; }
    public int getStockQuantity() { return stockQuantity; }

    @Override
    public String toString() {
        return String.format("%-6d %-25s %12.2f %8d", id, name, price, stockQuantity);
    }
}
