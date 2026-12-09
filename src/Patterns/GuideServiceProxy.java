package Patterns;
import Models.Guide;

public class GuideServiceProxy implements GuideService{

   //Gives the proxy access to the guide repository.
   private GuideRepository repository;

   //Constructor for the proxy, takes in a GuideRepository object.
   public GuideServiceProxy(GuideRepository repository){
    this.repository = repository;
   }

   @Override 
   public void addGuide(Guide guide){

    //Check if guide is null
    if (guide == null){
        return;
    }
    
    //Check if guide title is null or empty
    if (guide.getTitle() == null || guide.getTitle().isEmpty()){
        return;
    }

    //Check if platforms is null or empty
    if (guide.getPlatforms() == null || guide.getPlatforms().isEmpty()){
        return;
    }

    //Add guide
    repository.addGuide(guide);
   }

    @Override
    public void removeGuide(Guide guide){

        //Check if guide is null
        if (guide == null){
            return;
        }

        //Remove guide
        repository.removeGuide(guide);
    }
}

