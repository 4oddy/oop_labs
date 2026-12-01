import java.time.LocalDateTime;

public abstract class Worker {
  private Warehouse workplace;
  private LocalDateTime shiftEndsAt;
  private LocalDateTime busyUntil;
  private int shiftHours;
  private int balance;

  public boolean startShift(Warehouse warehouse, LocalDateTime now, int hours) {
    if (hours <= 0) {
      throw new IllegalArgumentException("Длительность смены должна быть положительной");
    }
    finishShift(now);
    if (shiftEndsAt != null) {
      throw new IllegalStateException("Смена уже идет");
    }
    if (!showsUp()) {
      return false;
    }
    workplace = warehouse;
    shiftHours = hours;
    shiftEndsAt = now.plusHours(hours);
    busyUntil = now;
    warehouse.assignWork(this);
    return true;
  }

  public void finishShift(LocalDateTime now) {
    if (shiftEndsAt != null && !now.isBefore(shiftEndsAt)) {
      balance += 300 * shiftHours;
      shiftEndsAt = null;
      workplace = null;
    }
  }

  public int getBalance() {
    return balance;
  }

  protected boolean showsUp() {
    return true;
  }

  protected void fine(int amount) {
    balance -= amount;
  }

  LocalDateTime availableFrom(LocalDateTime now) {
    return busyUntil.isAfter(now) ? busyUntil : now;
  }

  boolean canWorkUntil(Warehouse warehouse, LocalDateTime time) {
    return workplace == warehouse && shiftEndsAt != null && !time.isAfter(shiftEndsAt);
  }

  void reserveUntil(LocalDateTime time) {
    busyUntil = time;
  }
}
