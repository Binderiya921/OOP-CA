/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package learningrecourses;

import java.util.ArrayList;
import java.io.*;

/**
 * @author Binderiya Ganzorig
 */
public class ResourceManager{
    private ArrayList<LearningResource> resources = new ArrayList<>();

    public void add (LearningResource resource){
        resources.add(resource);
    }

    public ArrayList<LearningResource> getAll(){
        return resources;
    }

    public LearningResource findById(int id){

        for (LearningResource r : resources){
            if (r.getResourceId() == id){
                return r;
            }
        }
        return null;
    }

    public ArrayList<LearningResource> search(String query){

        ArrayList<LearningResource> results = new ArrayList<>();

        query = query.toLowerCase();

        for (LearningResource r : resources){
            if (r.getTitle().toLowerCase().contains(query) || r.getSubject().toLowerCase().contains(query)|| r.getType().toLowerCase().contains(query)){
                results.add(r);
            }
        }
        return results;
    }

    public void delete(int id){
        LearningResource resource = findById(id);
        if (resource != null){
            resources.remove(resource);
        } 
    }

    public void save() throws IOException{
        try (FileOutputStream file  = new FileOutputStream("Resources.dat");
             
            ObjectOutputStream out = new ObjectOutputStream(file)){
            out.writeObject(resources);
            }
    }

    public void load() throws IOException, ClassNotFoundException{

        try (FileInputStream file = new FileInputStream("Resources.dat");
             ObjectInputStream in = new ObjectInputStream(file)){
                resources = (ArrayList<LearningResource>) in.readObject();
            }
    }
}