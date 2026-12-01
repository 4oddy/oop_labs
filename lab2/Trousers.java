public class Trousers {
  private String size;
  private String material;
  private boolean hasLining;

  public Trousers(String size, String material, boolean hasLining) {
    setSize(size);
    setMaterial(material);
    this.hasLining = hasLining;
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

  public boolean getHasLining() {
    return hasLining;
  }

  public void setHasLining(boolean hasLining) {
    this.hasLining = hasLining;
  }

  public boolean fits(String requestedSize) {
    return size.equals(requestedSize);
  }

  public String featureDescription() {
    return "Подкладка: " + (hasLining ? "да" : "нет");
  }

  public String describe() {
    return "Брюки: размер " + size + ", материал — " + material
        + ". " + featureDescription() + ".";
  }
}
