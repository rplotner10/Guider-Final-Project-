package Patterns;

//Other classes will implement this interface to be notified of changes in the GuideService.
public interface GuideObserver {
    
    //This method acts as a notification. 
    //Based on what we discussed in class, this is how I implement the observer pattern.
    void update();

}
