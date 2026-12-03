// this file, and all accompanying files, are licensed
// to cadets enrolled in USAFA CS330 in the Fall 2025 term
// no commercial use of the code is licensed

import java.awt.image.BufferedImage;

/** abstract class that is parent class of
  * any plant class
  *
  */

  abstract class Plant {
    protected int xPos;
    protected int yPos;
    protected int size;
    protected BufferedImage image;
    protected int health;

  public void draw() {
    PvZ6.image(image, xPos, yPos, xPos+size, yPos-size);
  }

  public void setPosition(int xPos, int yPos){
    this.xPos = xPos;
    this.yPos = yPos;
  }

  public void takeDamage(int damage){
    health-=damage;
  }

  /* this method isn't actually needed
   * you can use instanceOf operator instead
   */
  public abstract boolean isSunflower();

  /* this method isn't actually needed
   * you can use instanceOf operator instead
   */
  public abstract boolean isPeashooter();

  public void die(){
    // TODO: remove from lawnSquare
  }

  public int getHealth(){
    return health;
  }

  abstract public void collectSun();
}
