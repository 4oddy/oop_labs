import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;

public final class Customer {
  private final String name;
  private final Address address;

  public Customer(String name, Address address) {
    this.name = name;
    this.address = address;
  }

  public String getName() {
    return name;
  }

  public Address getAddress() {
    return address;
  }

  public Optional<Order> placeOrder(DeliveryService service, Map<Product, Integer> products,
                                    LocalDateTime now,
                                    Predicate<Map<Product, Integer>> acceptPartial) {
    return service.placeOrder(this, products, now, acceptPartial);
  }
}
