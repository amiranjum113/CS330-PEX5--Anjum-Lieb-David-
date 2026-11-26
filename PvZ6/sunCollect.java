public class sunCollect {
    private static sunCollect sunCollectPtr = null;
    private int sunCollected;

    private sunCollect(){
        this.sunCollected = 50;
    }
    
    public static sunCollect getInstance(){
        if (sunCollectPtr == null){
            sunCollectPtr = new sunCollect();
        }
        return sunCollectPtr;
    }

    public int getValue(){
        return this.sunCollected;
    }

    public void incrementSun(int amount){
        if (amount>=0){
            this.sunCollected+=amount;
        }
    }

    public void decrementSun(int amount){
        if (this.sunCollected >= amount){
            this.sunCollected-=amount;
        }
    }

}
