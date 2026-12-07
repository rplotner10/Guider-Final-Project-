package Models;

public class GuideSection {

    //Added enum to avoid adding another class file.
    enum ContentType{
        TEXT,
        IMAGE,
        VIDEO
    }

    //Attributes
    private String heading;
    private String content;
    private ContentType type;
    
    //Constructor
    public GuideSection(String heading, String content, ContentType type){
        this.heading = heading;
        this.content = content;
        this.type = type;
    }
    //Getters
    public String getHeading() {
        return heading;
    }

    public String getContent() {
        return content;
    }

    public ContentType getType() {
        return type;
    }

    //Setters
    public void setHeading(String heading) {
        this.heading = heading;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setType(ContentType type) {
        this.type = type;
    }
    
}


