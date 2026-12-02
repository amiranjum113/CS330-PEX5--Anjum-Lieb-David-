// this file, and all accompanying files, are licensed
// to cadets enrolled in USAFA CS330 in the Fall 2025 term
// no commercial use of the code is licensed

class WallnutButton extends PlantButton {

  public WallnutButton(int xPos, int yPos, int sunRequired) {
    super(xPos, yPos, sunRequired, 0);
    image = PvZ6.loadImage("plant-peashooter.png");
  }

  public WallnutButton(int xPos, int yPos, int timeRequired, int timeHave) {
    super(xPos, yPos, timeRequired, timeHave, BUTTON_WIDTH, BUTTON_HEIGHT);
    image = PvZ6.loadImage("plant-peashooter.png");
  }

  public WallnutButton(int xPos, int yPos, int timeRequired, int timeHave, int bWidth, int bHeight) {
    super(xPos, yPos, timeRequired, timeHave, bWidth, bHeight);
    image = PvZ6.loadImage("plant-peashooter.png");
  }

  protected void checkMouseClick() {
    if (checkClickBounds()) {
      if (timerReady()) {
        selected = !selected;
        if (selected && sunCollect.getInstance().getValue()>=10) {
          pbController.readyToPlant(new Walnut(), this);
        } else {
          pbController.notReadyToPlant();
        }
      }
    }
  }
}
