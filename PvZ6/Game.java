// this file, and all accompanying files, are licensed
// to cadets enrolled in USAFA CS330 in the Fall 2025 term
// no commercial use of the code is licensed

import java.util.ArrayList;
import java.util.Iterator;

class Game{
   private Game theGame;
   private ArrayList<Zombie> zombies;  //multiple zombies in lanes
   private LawnSquare[][] lawn;
   public ArrayList<Pea> pea;

   private PlantButton sunFlowerButton;
   private PlantButton peaShooterButton;
   private PlantButton wallnutButton;
   private PlantButtonController plantButtonController;
   private collisionDetect collisionStrategy;


   private ObserverManager observerManager;
   private int zombieSpawnTimer;

   public Game theGame(){
      return theGame;
   }

   public ArrayList<Zombie> getZombies(){
      return zombies;
   }

   public ObserverManager getObserverManager(){
      return observerManager;
   }

   public Game(){
      initialize();
      theGame = this;
   }




   private void initialize(){
      sunFlowerButton = new SunflowerButton(30, 10, 300, 300);
      peaShooterButton = new PeashooterButton(30, 60, 500, 0);
      wallnutButton = new WallnutButton(30, 110, 200, 0);
      plantButtonController = PlantButtonController.getInstance();
      plantButtonController.registerButtonOne(sunFlowerButton);
      plantButtonController.registerButtonOne(peaShooterButton);
      plantButtonController.registerButtonOne(wallnutButton);

      observerManager = new ObserverManager();

      lawn = new LawnSquare[PvZ6.NUM_ROWS][PvZ6.NUM_COLS];
      for (int row = 0; row < PvZ6.NUM_ROWS; row++) {
         for (int col = 0; col < PvZ6.NUM_COLS; col++){
            int x = PvZ6.LAWN_SIZE*col + PvZ6.LAWN_LEFT_EDGE;
            int y = row * PvZ6.LAWN_SIZE;
            lawn[row][col] = new LawnSquare(x, y);
         }
      }

      pea = new ArrayList<Pea>();
      zombies = new ArrayList<Zombie>();
      collisionStrategy = new peaZombieCollision();
      zombieSpawnTimer = 300;
      spawnZombie();
   }

   private void spawnZombie(){
      int randomLane = (int)(Math.random()*PvZ6.NUM_ROWS);
      int spawnX = PvZ6.NUM_COLS * PvZ6.LAWN_SIZE + PvZ6.LAWN_LEFT_EDGE;
      int spawnY = (randomLane + 1)* PvZ6.LAWN_SIZE;

      zombies.add(new Zombie(spawnX, spawnY, 40, observerManager));
   }

   public void draw(){
      update();

      PvZ6.background(0, 150, 0);   // middle green
      PvZ6.fill(50);                //dark gray
      PvZ6.rect(0, 0, PvZ6.LAWN_LEFT_EDGE, PvZ6.height); // place for plant buttons
      PvZ6.fill(255);
      PvZ6.text("sun: "+sunCollect.getInstance().getValue(), 10, PvZ6.height-30);

      sunFlowerButton.update();
      sunFlowerButton.draw();
      peaShooterButton.update();
      peaShooterButton.draw();
      wallnutButton.update();
      wallnutButton.draw();

      for(int row =0; row<PvZ6.NUM_ROWS; row++){
         for(int col = 0; col<PvZ6.NUM_COLS; col++){
            lawn[row][col].draw();
         }
      }

      for (Pea p : pea) {
         p.draw();
      }

      for (Zombie z: zombies){
         z.draw();
      }
   }

   public void update(){
      zombieSpawnTimer--;
      if (zombieSpawnTimer <= 0){
         spawnZombie();
         zombieSpawnTimer = 300;
      }

      for (Zombie z : zombies) {
         if (z.getX() <= PvZ6.LAWN_LEFT_EDGE) {
            PvZ6.noLoop();
            System.out.println("You Lose!");
            System.exit(0);
            return;
         }
      }

      Iterator<Pea> it = pea.iterator();
      while (it.hasNext()){
         Pea p = it.next();
         Iterator<Zombie> zombieIt = zombies.iterator();
         while(zombieIt.hasNext()){
            Zombie z = zombieIt.next();
            if (collisionStrategy.checkCollision(p, z)){
               z.takeDamage(20);
               it.remove();
               //dying zombie logic
               if (z.getHealth() <= 0){
                  zombieIt.remove();
               }
               break;
            }
         }
      }

      for (Zombie z: zombies){
         boolean touchingPlant = false;
         for (int row=0; row<PvZ6.NUM_ROWS; row++){
            for (int col=0; col<PvZ6.NUM_COLS;col++){
               LawnSquare ls = lawn[row][col];
               Plant p = ls.getPlant();

               if (p!=null
               && z.getY()==ls.getYPos()+PvZ6.LAWN_SIZE
               && z.getX()<=ls.getXPos()+PvZ6.LAWN_SIZE
               && z.getX() + 40 >= ls.getXPos()){
                  touchingPlant = true;
                  z.setEating(touchingPlant);
                  p.takeDamage(1);
                  
                  if (p.getHealth()<=0){
                     ls.removePlant();
                     z.setEating(false);
                  }
                  break;
               }
            }
            if (touchingPlant){
               break;
            }
         }
         if (!touchingPlant){
            z.setEating(false);
         }
      }
   }

   public void mouseClicked() {
      sunFlowerButton.checkMouseClick();
      peaShooterButton.checkMouseClick();
      wallnutButton.checkMouseClick();
      for(int row =0; row<PvZ6.NUM_ROWS; row++){
         for(int col = 0; col<PvZ6.NUM_COLS; col++){
            lawn[row][col].mouseClick();
         }
      }
   }

}
