
public class peaZombieCollision implements collisionDetect {
    
    @Override
    public boolean checkCollision(Pea pea, Zombie z){
        boolean sameRow =pea.getY()==z.getY();
        boolean hitX = pea.getX() >= z.getX();
        return sameRow && hitX;
    }
}
