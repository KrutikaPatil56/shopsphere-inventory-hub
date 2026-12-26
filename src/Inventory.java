import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Holds the product catalog in memory. */
public class Inventory {
    private final List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        if (findById(product.getId()) != null) {
            throw new IllegalArgumentException("A product with ID " + product.getId() + " already exists.");
        }
        products.add(product);
    }

    /** Returns the matching product, or null if there is none. */
    public Product findById(int id) {
        for (Product product : products) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }

    /** Read-only view, so callers cannot bypass addProduct(). */
    public List<Product> listProducts() {
        return Collections.unmodifiableList(products);
    }

    /** Products whose stock is below the threshold. */
    public List<Product> lowStockAlert(int threshold) {
        List<Product> lowStock = new ArrayList<>();
        for (Product product : products) {
            if (product.getStockQuantity() < threshold) {
                lowStock.add(product);
            }
        }
        return lowStock;
    }
}
