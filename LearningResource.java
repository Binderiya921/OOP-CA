/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package learningrecourses;

import java.io.Serializable;

/**
 * @author Binderiya Ganzorig
 */
public abstract class LearningResource implements Serializable{

    private int resourceId;
    private String title;
    private String subject;
    private String type;
    String resourceURL;

    public LearningResource(int resourceId, String title, String subject, String type, String resourceURL){
        this.resourceId = resourceId;
        this.title = title;
        this.subject = subject;
        this.type = type;
        this.resourceURL = resourceURL;
    }

    public int getResourceId() {
        return resourceId;
    }

    public String getTitle() {
        return title;
    }

    public String getSubject() {
        return subject;
    }

    public String getType() {
        return type;
    }

    public String getResourceURL() {
        return resourceURL;
    }

    public abstract String getDetails();
}
