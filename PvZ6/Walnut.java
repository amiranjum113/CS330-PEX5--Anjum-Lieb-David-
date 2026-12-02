// this file, and all accompanying files, are licensed
// to cadets enrolled in USAFA CS330 in the Fall 2025 term
// no commercial use of the code is licensed

/**
 * this is a plant that produces sunshine
 */
class Walnut extends Plant {

  public Walnut() {
    this(60);
  }

  public Walnut(int size) {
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

  public void collectSun(){
    
  }
}
