/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package learningrecourses;

/**
 * @author Binderiya Ganzorig
 */
public class TextResource extends LearningResource{
    
    private String content;

    public TextResource(int resourceId, String title, String subject, String resourceURL, String content){
        super(resourceId, title, subject, "Text", resourceURL);
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
    
    @Override
    public String getDetails() {
        return content;
    }
}
