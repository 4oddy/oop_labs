public class Hat {
  private String size;
  private String material;
  private boolean hasEarCoverage;

  public Hat(String size, String material, boolean hasEarCoverage) {
    setSize(size);
    setMaterial(material);
    this.hasEarCoverage = hasEarCoverage;
  }

  public String getSize() {
    return size;
  }

  public final void setSize(String size) {
    if (size == null || size.isBlank()) {
      throw new IllegalArgumentException("Размер должен быть указан");
    }
    this.size = size;
  }

  public String getMaterial() {
    return material;
  }

  public final void setMaterial(String material) {
    if (material == null || material.isBlank()) {
      throw new IllegalArgumentException("Материал должен быть указан");
    }
    this.material = material;
  }

  public boolean getHasEarCoverage() {
    return hasEarCoverage;
  }

  public void setHasEarCoverage(boolean hasEarCoverage) {
    this.hasEarCoverage = hasEarCoverage;
  }

  public boolean fits(String requestedSize) {
    return size.equals(requestedSize);
  }

  public String featureDescription() {
    return "Закрывает уши: " + (hasEarCoverage ? "да" : "нет");
  }

  public String describe() {
    return "Головной убор: размер " + size + ", материал — " + material
        + ". " + featureDescription() + ".";
  }
}
