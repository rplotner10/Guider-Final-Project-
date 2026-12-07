package Models;
import java.util.ArrayList;

public class Guide {
    private String title;
    private String author;
    private String description;

    private ArrayList<Platform> platforms;
    private ArrayList<String> tags;
    private ArrayList<GuideSection> sections;

    public Guide(String title, String author, String description) {

    this.title = title;
    this.author = author;
    this.description = description;

    platforms = new ArrayList<>();
    tags = new ArrayList<>();
    sections = new ArrayList<>();
    }

    public String getTitle() {
    return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor(){
        return author;
    }

    public void setAuthor(String author){
        this.author = author;
    }

    public String getDescription(){
        return description;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public void addPlatform(Platform platform){
        platforms.add(platform);
    }

    public void removePlatform(Platform platform){
        platforms.remove(platform);
    }

    public void addTag(String tag){
        tags.add(tag);
    }

    public void removeTag(String tag){
        tags.remove(tag);
    }

    public void addSection(GuideSection section){
        sections.add(section);
    }

    public void removeSection(GuideSection section){
        sections.remove(section);
    }

    public ArrayList<Platform> getPlatforms(){
        return platforms;
    }

    public ArrayList<String> getTags(){
        return tags;
    }

    public ArrayList<GuideSection> getSections(){
        return sections;
    }
    
}