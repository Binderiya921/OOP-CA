/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package learningrecourses;

import java.io.File;
import javax.swing.JOptionPane;

/**
 * @author Binderiya Ganorig
 */
public class LearningResources {
    
    public static ResourceManager manager = new ResourceManager();
    
    public static void main(String[] args) {
        
        java.awt.EventQueue.invokeLater(() -> {

            try{
                File file = new File("Resources.dat");

                if(file.exists()){
                    manager.load();
                }else{
                    addSamples();
                    manager.save();
                }
                new ResourceBrowser().setVisible(true);
            }catch (Exception e){
                JOptionPane.showMessageDialog(null, "Error loading resources.");
            }
        });
    }
    
    public static void addSamples(){

        manager.add(new TextResource(
            1,
            "Introduction to Algebra",
            "Mathematics",
            "",
            "Algebra uses letters to represent numbers."
            + "\nExample: 2x + 4 = 10"
            + "\nx = 3"));
        manager.add(new TextResource(
            2,
            "English Grammar Basics",
            "English",
            "",
            "Nouns describe people, places and things."
            + "\nVerbs describe actions or states."));
        manager.add(new TextResource(
            3,
            "The Solar System",
            "Science",
            "",
            "The solar system contains eight planets."));
        manager.add(new TextResource(
            4,
            "World History",
            "Social Studies",
            "",
            "Learn about Ancient Egypt, the Roman Empire and the Industrial Revolution."));
        manager.add(new VideoResource(
            5,
            "Introduction to Geometry",
            "Mathematics",
            "https://www.youtube.com/watch?v=302eJ3TzJQU",
            34));
        manager.add(new VideoResource(
            6,
            "English Conversation Practice",
            "English",
            "https://www.youtube.com/watch?v=henIVlCPVIY",
            33));
        manager.add(new VideoResource(
            7,
            "The Solar System Explained",
            "Science",
            "https://www.youtube.com/watch?v=libKVRa01L8",
            4));
        manager.add(new VideoResource(
            8,
            "Ancient Egypt",
            "Social Studies",
            "https://www.youtube.com/watch?v=hO1tzmi1V5g",
            6));
    }
}
