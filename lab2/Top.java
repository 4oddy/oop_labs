public class Top {
  private String size;
  private String material;
  private boolean hasLongSleeves;

  public Top(String size, String material, boolean hasLongSleeves) {
    setSize(size);
    setMaterial(material);
    this.hasLongSleeves = hasLongSleeves;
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

  public boolean getHasLongSleeves() {
    return hasLongSleeves;
  }

  public void setHasLongSleeves(boolean hasLongSleeves) {
    this.hasLongSleeves = hasLongSleeves;
  }

  public boolean fits(String requestedSize) {
    return size.equals(requestedSize);
  }

  public String featureDescription() {
    return "Длинные рукава: " + (hasLongSleeves ? "да" : "нет");
  }

  public String describe() {
    return "Верх: размер " + size + ", материал — " + material
        + ". " + featureDescription() + ".";
  }
}
