public final class SummerClothingFactory extends ClothingFactory {
  private String topMaterial;
  private String trousersMaterial;
  private String hatMaterial;

  public SummerClothingFactory(String topSize, String trousersSize, String hatSize) {
    super(topSize, trousersSize, hatSize);
    topMaterial = "хлопок";
    trousersMaterial = "лён";
    hatMaterial = "солома";
  }

  public String getTopMaterial() {
    return topMaterial;
  }

  public void setTopMaterial(String topMaterial) {
    this.topMaterial = topMaterial;
  }

  public String getTrousersMaterial() {
    return trousersMaterial;
  }

  public void setTrousersMaterial(String trousersMaterial) {
    this.trousersMaterial = trousersMaterial;
  }

  public String getHatMaterial() {
    return hatMaterial;
  }

  public void setHatMaterial(String hatMaterial) {
    this.hatMaterial = hatMaterial;
  }

  @Override
  public Top createTop() {
    return new Top(getTopSize(), topMaterial, false);
  }

  @Override
  public Trousers createTrousers() {
    return new Trousers(getTrousersSize(), trousersMaterial, false);
  }

  @Override
  public Hat createHat() {
    return new Hat(getHatSize(), hatMaterial, false);
  }
}
