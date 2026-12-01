public abstract class ClothingFactory {
  private String topSize;
  private String trousersSize;
  private String hatSize;

  protected ClothingFactory(String topSize, String trousersSize, String hatSize) {
    this.topSize = topSize;
    this.trousersSize = trousersSize;
    this.hatSize = hatSize;
  }

  public String getTopSize() {
    return topSize;
  }

  public void setTopSize(String topSize) {
    this.topSize = topSize;
  }

  public String getTrousersSize() {
    return trousersSize;
  }

  public void setTrousersSize(String trousersSize) {
    this.trousersSize = trousersSize;
  }

  public String getHatSize() {
    return hatSize;
  }

  public void setHatSize(String hatSize) {
    this.hatSize = hatSize;
  }

  public abstract Top createTop();

  public abstract Trousers createTrousers();

  public abstract Hat createHat();

  private static void showOutfit(ClothingFactory factory) {
    System.out.println(factory.createTop().describe());
    System.out.println(factory.createTrousers().describe());
    System.out.println(factory.createHat().describe());
  }

  public static void main(String[] args) {
    System.out.println("Зимний комплект");
    showOutfit(new WinterClothingFactory("M", "46", "56"));

    System.out.println();
    System.out.println("Летний комплект");
    showOutfit(new SummerClothingFactory("M", "46", "56"));
  }
}
