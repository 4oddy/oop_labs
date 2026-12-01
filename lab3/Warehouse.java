import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public final class Warehouse {
  private final Address address;
  private final LocalTime opensAt;
  private final LocalTime closesAt;
  private final Map<Product, Integer> stock = new HashMap<>();
  private final Set<Worker> workers = new LinkedHashSet<>();

  public Warehouse(Address address) {
    this(address, LocalTime.MIDNIGHT, LocalTime.MIDNIGHT);
  }

  public Warehouse(Address address, LocalTime opensAt, LocalTime closesAt) {
    this.address = address;
    this.opensAt = opensAt;
    this.closesAt = closesAt;
  }

  public void replenish(Supplier supplier, Map<Product, Integer> request) {
    supplier.supply(request).forEach((product, quantity) ->
        stock.merge(product, quantity, Integer::sum));
  }

  public int getStock(Product product) {
    return stock.getOrDefault(product, 0);
  }

  void assignWork(Worker worker) {
    workers.add(worker);
  }

  void finishShifts(LocalDateTime now) {
    workers.forEach(worker -> worker.finishShift(now));
  }

  private LocalDateTime closingTime(LocalDateTime now) {
    if (opensAt.equals(closesAt)) {
      return LocalDateTime.MAX;
    }
    LocalDateTime opening = now.toLocalDate().atTime(opensAt);
    LocalDateTime closing = now.toLocalDate().atTime(closesAt);
    if (closesAt.isBefore(opensAt)) {
      if (now.isBefore(closing)) {
        opening = opening.minusDays(1);
      } else {
        closing = closing.plusDays(1);
      }
    }
    return now.isBefore(opening) ? now : closing;
  }

  Optional<Assignment> quote(Customer customer, Map<Product, Integer> request,
                             LocalDateTime now) {
    LocalDateTime closing = closingTime(now);
    Map<Product, Integer> products = Order.takeAvailable(new HashMap<>(stock), request);
    if (!now.isBefore(closing) || products.isEmpty()) {
      return Optional.empty();
    }

    Assignment best = null;
    long travelSeconds = address.travelSecondsTo(customer.getAddress());
    for (Worker worker : workers) {
      if (!(worker instanceof Picker picker)) {
        continue;
      }
      LocalDateTime start = picker.availableFrom(now);
      LocalDateTime assembled = picker.assemblyEnd(start, products.size());
      if (!picker.canWorkUntil(this, assembled)) {
        continue;
      }

      for (Worker candidate : workers) {
        if (!(candidate instanceof Courier courier)) {
          continue;
        }
        LocalDateTime pickup = courier.availableFrom(assembled);
        if (!pickup.isBefore(closing)) {
          continue;
        }
        LocalDateTime delivered = courier.deliveryTime(pickup, travelSeconds);
        LocalDateTime returned = delivered.plusSeconds(travelSeconds);
        if (courier.canWorkUntil(this, returned)
            && (best == null || delivered.isBefore(best.order().expectedDeliveryAt()))) {
          Order order = new Order(this, customer, products, start, pickup, delivered, returned);
          best = new Assignment(order, picker, assembled, courier);
        }
      }
    }
    return Optional.ofNullable(best);
  }

  void accept(Assignment assignment) {
    Order.takeAvailable(stock, assignment.order().products());
    assignment.picker().reserveUntil(assignment.assembledAt());
    assignment.courier().reserveUntil(assignment.order().courierReturnsAt());
  }

  record Assignment(Order order, Picker picker, LocalDateTime assembledAt, Courier courier) {}
}
