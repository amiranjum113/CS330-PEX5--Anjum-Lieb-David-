// this file, and all accompanying files, are licensed
// to cadets enrolled in USAFA CS330 in the Fall 2025 term
// no commercial use of the code is licensed

/**
 * this is a plant that produces sunshine
 */
class Wallnut extends Plant {

  public Wallnut() {
    this(60);
  }

  public Wallnut(int size) {
    health = PvZ6.WALNUT_HEALTH;
    this.size = size;
    image = PvZ6.loadImage("Wallnut2009HD.png");
  }

  public void draw() {
    super.draw();
  }

  public boolean isWalnut() {
    return true;
  }

  public boolean isSunflower() {
    return false;
  }

  public boolean isPeashooter() {
    return false;
  }

  //not implemented since wallnut does not collect suns
  public void collectSun(){

  }
}
