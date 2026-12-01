public final class WinterClothingFactory extends ClothingFactory {
  private String topMaterial;
  private String trousersMaterial;
  private String hatMaterial;

  public WinterClothingFactory(String topSize, String trousersSize, String hatSize) {
    super(topSize, trousersSize, hatSize);
    topMaterial = "флис";
    trousersMaterial = "плотная шерсть";
    hatMaterial = "шерсть";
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
    return new Top(getTopSize(), topMaterial, true);
  }

  @Override
  public Trousers createTrousers() {
    return new Trousers(getTrousersSize(), trousersMaterial, true);
  }

  @Override
  public Hat createHat() {
    return new Hat(getHatSize(), hatMaterial, true);
  }
}
