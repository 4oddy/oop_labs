import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public record Order(Warehouse warehouse, Customer customer, Map<Product, Integer> products,
                    LocalDateTime assemblyStartsAt, LocalDateTime pickupAt,
                    LocalDateTime expectedDeliveryAt, LocalDateTime courierReturnsAt) {
  public Order {
    products = Map.copyOf(products);
  }

  public boolean isDeliveredAt(LocalDateTime time) {
    return !time.isBefore(expectedDeliveryAt);
  }

  static Map<Product, Integer> takeAvailable(Map<Product, Integer> stock,
                                               Map<Product, Integer> request) {
    Map<Product, Integer> available = new HashMap<>();
    request.forEach((product, quantity) -> {
      int taken = Math.min(quantity, stock.getOrDefault(product, 0));
      if (taken > 0) {
        available.put(product, taken);
        stock.merge(product, -taken, Integer::sum);
      }
    });
    return available;
  }
}
