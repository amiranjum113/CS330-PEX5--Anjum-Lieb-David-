import java.util.ArrayList;

public class ObserverManager{
    private ArrayList<Observer> observers;

    //constructor
    public ObserverManager(){
        observers = new ArrayList<Observer>();
    }

    //add functions that need to observer
    public void attach(Observer o){
        if (!this.observers.contains(o)){
            this.observers.add(o);
        }
    }
    //detach
    public void detach(Observer o){
        if(this.observers.contains(o)){
            this.observers.remove(o);
        }
    }

    public void notifyObservers(Zombie z){
        for (Observer o: observers){
            o.update(z);
        }
    }
}