package Patterns;
import Models.Guide;

//The interface defines the methods that the GuideServiceProxy class must implement. 
public interface GuideService {
    
    void addGuide(Guide guide);
    void removeGuide(Guide guide);

}
