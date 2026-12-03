// this file, and all accompanying files, are licensed
// to cadets enrolled in USAFA CS330 in the Fall 2025 term
// no commercial use of the code is licensed

import java.awt.image.BufferedImage;

/** everyone knows what a zombie is
  *
  */
public class Zombie{
  private int xPos;
  private int yPos;
  private int size;
  private BufferedImage image;
  private int speed;
  private boolean isEating = false;
  // moveCounter counts down, when
  // the value reaches zero, the
  // zombie moves forward one and the
  // counter resets
  private int moveCounter;
  private ObserverManager observerManager;
  private int health = 60;

  public Zombie(int xPos, int yPos) {
    this(xPos, yPos, 60);

  }

  public Zombie(int xPos, int yPos, int size) {
    this.xPos = xPos;
    this.yPos = yPos;
    this.size = size;
    speed = PvZ6.ZOMBIE_SPEED;
    moveCounter = speed;
    image = PvZ6.loadImage("ZombieHD.png");
    observerManager = new ObserverManager();
  }

  public Zombie (int X, int Y, int size, ObserverManager observerManager){
    this.xPos = X;
    this.yPos = Y;
    this.size = size;
    this.observerManager = observerManager;
    speed = PvZ6.ZOMBIE_SPEED;
    moveCounter = speed;
    image = PvZ6.loadImage("ZombieHD.png");
    observerManager = new ObserverManager();
  }

  public void setEating(boolean eating){
    this.isEating = eating;
  }

  public int getX(){
    return this.xPos;
  }

  public int getY(){
    return this.yPos;
  }

  public int getHealth(){
    return this.health;
  }

  public ObserverManager getObserverManage(){
    return this.observerManager;
  }

  public void takeDamage(int amount){
    this.health -= amount;
  }

  public void draw() {
    update();
    PvZ6.image(image, xPos, yPos, xPos+size, yPos-size*400/250);
  }

  public void update(){
    //if the zombie is not eating it will behave normally
    //if it is eating it will stop updating
    if (!isEating){
      moveCounter--;
      if(moveCounter == 0){
        xPos -= 1;
        moveCounter = speed;
        this.observerManager.notifyObservers(this);
      }
    }
  }

  public void addObserver(Observer o){
    this.observerManager.attach(o);
  }
}
