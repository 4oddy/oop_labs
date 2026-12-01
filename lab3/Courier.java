import java.time.LocalDateTime;
import java.util.Random;

public final class Courier extends Worker {
  private final Random random;
  private final double absenceProbability;
  private final int absenceFine;

  public Courier() {
    this(0, 0, new Random());
  }

  public Courier(double absenceProbability, int absenceFine, Random random) {
    if (!(absenceProbability >= 0 && absenceProbability <= 1) || absenceFine < 0) {
      throw new IllegalArgumentException("Некорректная вероятность или штраф");
    }
    this.absenceProbability = absenceProbability;
    this.absenceFine = absenceFine;
    this.random = random;
  }

  @Override
  protected boolean showsUp() {
    if (random.nextDouble() < absenceProbability) {
      fine(absenceFine);
      return false;
    }
    return true;
  }

  LocalDateTime deliveryTime(LocalDateTime pickup, long travelSeconds) {
    return pickup.plusSeconds(120 + travelSeconds);
  }
}
