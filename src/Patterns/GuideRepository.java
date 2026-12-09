package Patterns;
import Models.Guide;
import java.util.ArrayList;


public class GuideRepository {

    //The collection of guides in the repositories
    private ArrayList<Guide> guides;
    private ArrayList<GuideObserver> observers;

    //Constructor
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

    //Notifies all the observers of a change in the repository.
    public void notifyObservers(){
        for(GuideObserver observer : observers){
            observer.update();
        }
    }
    //Adds a guide to the repository and notifies observers of the change.
    public void addGuide(Guide guide){
        guides.add(guide);
        notifyObservers();
    }

    //Removes a guide from the repository and then notifies the observers of the change.
    public void removeGuide(Guide guide){
        guides.remove(guide);
        notifyObservers();
    }

    //This returns a copy, protecting the repository's original collection.
    public ArrayList<Guide> getGuides(){
        return new ArrayList<>(guides);
    }
}
