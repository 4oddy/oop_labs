import java.util.HashMap;
import java.util.Map;

public final class Supplier {
  private final Map<Product, Integer> stock;

  public Supplier(Map<Product, Integer> stock) {
    this.stock = new HashMap<>(stock);
  }

  public Map<Product, Integer> supply(Map<Product, Integer> request) {
    return Order.takeAvailable(stock, request);
  }
}
