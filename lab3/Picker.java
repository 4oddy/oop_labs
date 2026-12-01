import java.time.LocalDateTime;

public final class Picker extends Worker {
  LocalDateTime assemblyEnd(LocalDateTime start, int productIds) {
    return start.plusSeconds(45L * productIds);
  }
}
