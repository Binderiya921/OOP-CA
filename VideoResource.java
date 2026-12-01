/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package learningrecourses;

/**
 * @author Binderiya Ganzorig
 */
public class VideoResource extends LearningResource{
    
    private int durationMinutes;

    public VideoResource(int resourceId, String title, String subject, String resourceURL, int durationMinutes){
        super(resourceId, title, subject, "Video", resourceURL);
        this.durationMinutes = durationMinutes;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }
    
    @Override
     public String getDetails() {
        return "Duration: " + durationMinutes + " minutes\n\n" + "Video URL: " + getResourceURL();
    }
}
