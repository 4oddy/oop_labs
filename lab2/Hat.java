public class Hat {
  private String size;
  private String material;
  private boolean hasEarCoverage;

  public Hat(String size, String material, boolean hasEarCoverage) {
    this.size = size;
    this.material = material;
    this.hasEarCoverage = hasEarCoverage;
  }

  public String getSize() {
    return size;
  }

  public void setSize(String size) {
    this.size = size;
  }

  public String getMaterial() {
    return material;
  }

  public void setMaterial(String material) {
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
