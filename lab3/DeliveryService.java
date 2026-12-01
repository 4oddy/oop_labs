import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;

public final class DeliveryService {
  private final List<Warehouse> warehouses;

  public DeliveryService(Warehouse... warehouses) {
    this.warehouses = List.of(warehouses);
  }

  public Customer registerCustomer(String name, Address address) {
    return new Customer(name, address);
  }

  public void finishShifts(LocalDateTime now) {
    warehouses.forEach(warehouse -> warehouse.finishShifts(now));
  }

  Optional<Order> placeOrder(Customer customer, Map<Product, Integer> products,
                             LocalDateTime now, Predicate<Map<Product, Integer>> acceptPartial) {
    Map<Product, Integer> request = Map.copyOf(products);
    if (request.values().stream().anyMatch(quantity -> quantity <= 0)) {
      throw new IllegalArgumentException("Количество товара должно быть положительным");
    }

    finishShifts(now);
    Optional<Warehouse.Assignment> best = warehouses.stream()
        .flatMap(warehouse -> warehouse.quote(customer, request, now).stream())
        .min(Comparator.comparing(assignment -> assignment.order().expectedDeliveryAt()));
    if (best.isEmpty()) {
      return Optional.empty();
    }

    Warehouse.Assignment assignment = best.get();
    Order order = assignment.order();
    if (!order.products().equals(request) && !acceptPartial.test(order.products())) {
      return Optional.empty();
    }
    order.warehouse().accept(assignment);
    return Optional.of(order);
  }
}
