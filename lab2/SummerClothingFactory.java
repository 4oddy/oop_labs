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

  public final void setTopMaterial(String topMaterial) {
    if (topMaterial == null || topMaterial.isBlank()) {
      throw new IllegalArgumentException("Материал должен быть указан");
    }
    this.topMaterial = topMaterial;
  }

  public String getTrousersMaterial() {
    return trousersMaterial;
  }

  public final void setTrousersMaterial(String trousersMaterial) {
    if (trousersMaterial == null || trousersMaterial.isBlank()) {
      throw new IllegalArgumentException("Материал должен быть указан");
    }
    this.trousersMaterial = trousersMaterial;
  }

  public String getHatMaterial() {
    return hatMaterial;
  }

  public final void setHatMaterial(String hatMaterial) {
    if (hatMaterial == null || hatMaterial.isBlank()) {
      throw new IllegalArgumentException("Материал должен быть указан");
    }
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
