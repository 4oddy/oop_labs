public record Address(int x, int y) {
  public Address {
    if (x < 1 || x > 100 || y < 1 || y > 100) {
      throw new IllegalArgumentException("Координаты должны быть от 1 до 100");
    }
  }

  public long travelSecondsTo(Address destination) {
    return Math.round(30 * Math.hypot(x - destination.x, y - destination.y));
  }
}
