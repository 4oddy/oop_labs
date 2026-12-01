public class Top {
  private String size;
  private String material;
  private boolean hasLongSleeves;

  public Top(String size, String material, boolean hasLongSleeves) {
    this.size = size;
    this.material = material;
    this.hasLongSleeves = hasLongSleeves;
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
