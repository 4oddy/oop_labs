import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    LocalDateTime now = LocalDateTime.of(2026, 12, 1, 10, 0);
    Product bread = new Product("Хлеб");
    Product milk = new Product("Молоко");

    taskOne(now, bread, milk);
    taskTwo(now, bread, milk);
  }

  private static void taskOne(LocalDateTime now, Product bread, Product milk) {
    Warehouse warehouse = new Warehouse(new Address(1, 1));
    DeliveryService service = new DeliveryService(warehouse);
    Supplier supplier = new Supplier(Map.of(bread, 3, milk, 1));
    Picker picker = new Picker();
    Courier courier = new Courier();
    Customer customer = service.registerCustomer("Анна", new Address(4, 5));

    warehouse.replenish(supplier, Map.of(bread, 5, milk, 1));
    assert warehouse.getStock(bread) == 3;
    picker.startShift(warehouse, now, 1);
    courier.startShift(warehouse, now, 1);

    Order order = customer.placeOrder(service, Map.of(bread, 3, milk, 2), now,
        available -> true).orElseThrow();
    assert order.products().equals(Map.of(bread, 3, milk, 1));
    assert warehouse.getStock(bread) == 0;
    assert order.pickupAt().equals(now.plusSeconds(90));
    assert order.expectedDeliveryAt().equals(now.plusSeconds(360));
    assert !order.isDeliveredAt(now);
    assert order.isDeliveredAt(now.plusSeconds(360));
    assert order.courierReturnsAt().equals(now.plusSeconds(510));

    warehouse.replenish(new Supplier(Map.of(bread, 1)), Map.of(bread, 1));
    Order next = customer.placeOrder(service, Map.of(bread, 1), now,
        available -> true).orElseThrow();
    assert next.pickupAt().equals(order.courierReturnsAt());

    service.finishShifts(now.plusHours(1));
    assert picker.getBalance() == 300 && courier.getBalance() == 300;
    boolean startedAgain = courier.startShift(warehouse, now.plusHours(1), 2);
    assert startedAgain;
    service.finishShifts(now.plusHours(3));
    assert courier.getBalance() == 900;
    System.out.println("Задание 1. Заказ доставлен в " + order.expectedDeliveryAt().toLocalTime());
  }

  private static void taskTwo(LocalDateTime now, Product bread, Product milk) {
    Warehouse nearby = new Warehouse(new Address(4, 5), LocalTime.of(9, 0), LocalTime.of(18, 0));
    Warehouse distant = new Warehouse(new Address(1, 1));
    Warehouse closed = new Warehouse(new Address(4, 5), LocalTime.of(12, 0), LocalTime.of(20, 0));
    DeliveryService service = new DeliveryService(distant, closed, nearby);
    Customer customer = service.registerCustomer("Иван", new Address(4, 5));
    Supplier supplier = new Supplier(Map.of(bread, 3));
    for (Warehouse warehouse : new Warehouse[]{nearby, distant, closed}) {
      warehouse.replenish(supplier, Map.of(bread, 1));
      new Picker().startShift(warehouse, now, 1);
      new Courier().startShift(warehouse, now, 1);
    }

    Courier absent = new Courier(1, 100, new Random());
    boolean showedUp = absent.startShift(nearby, now, 1);
    assert !showedUp && absent.getBalance() == -100;

    Map<Product, Integer> request = Map.of(bread, 1, milk, 1);
    Optional<Order> rejected = customer.placeOrder(service, request, now, available -> false);
    assert rejected.isEmpty() && nearby.getStock(bread) == 1;

    Optional<Order> result;
    try (Scanner scanner = new Scanner(System.in)) {
      result = customer.placeOrder(service, request, now, available -> {
        System.out.println("Задание 2. Доступно: " + available + ". Оформить неполный заказ? (да/нет)");
        return scanner.hasNextLine() && scanner.nextLine().strip().equalsIgnoreCase("да");
      });
    }

    if (result.isPresent()) {
      Order order = result.get();
      assert order.warehouse() == nearby;
      assert order.expectedDeliveryAt().equals(now.plusSeconds(165));
      assert nearby.getStock(bread) == 0 && distant.getStock(bread) == 1 && closed.getStock(bread) == 1;
      System.out.println("Ожидаемая доставка в " + order.expectedDeliveryAt().toLocalTime());
    } else {
      assert nearby.getStock(bread) == 1;
      System.out.println("Заказ отменён.");
    }
  }
}
