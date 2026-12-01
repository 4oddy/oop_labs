public class Trousers {
  private String size;
  private String material;
  private boolean hasLining;

  public Trousers(String size, String material, boolean hasLining) {
    this.size = size;
    this.material = material;
    this.hasLining = hasLining;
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
