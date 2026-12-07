package Patterns;
import Models.Guide;
import java.util.ArrayList;


public class GuideRepository {

    private ArrayList<Guide> guides;
    private ArrayList<GuideObserver> observers;

    public GuideRepository(){
        guides = new ArrayList<>();
        observers = new ArrayList<>();
    }

    public void addObserver(GuideObserver observer){
        observers.add(observer);
    }

    public void removeObserver(GuideObserver observer){
        observers.remove(observer);
    }

    public void notifyObservers(){
        for(GuideObserver observer : observers){
            observer.update();
        }
    }

    public void addGuide(Guide guide){
        guides.add(guide);
        notifyObservers();
    }

    public void removeGuide(Guide guide){
        guides.remove(guide);
        notifyObservers();
    }

    //This returns a copy, protecting the repository's original collection.
    public ArrayList<Guide> getGuides(){
        return new ArrayList<>(guides);
    }
}
