package models;
import java.time.LocalDate;


// Task model class
public class Task{
    private int id = 1;
    private String title;
    private String description;
    private LocalDate dueDate;
    private boolean isCompleted;


    public Task(int id, String title, String description, LocalDate dueDate, boolean isCompleted) {
        this.id = id++;
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.isCompleted = isCompleted;
    }
    // Getters 
    public int getId() {
        return id;
    }
    public String getTitle() {
        return title;
    }
    public String getDescription() {
        return description;
    }
    public LocalDate getDueDate() {
        return dueDate;
    }
    public boolean getIsCompleted() {
        return isCompleted;
    }

    // Setters
    public void setTitle(String title) {
        this.title = title;
    }
    public void setDescription(String description){
        this.description = description;
    }
    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
    public void setCompleted(boolean isCompleted) {
            
        this.isCompleted = isCompleted;
    }
    
    public void setAsCompleted(){
        this.isCompleted = true;
        
    }
    
    public String toString() {
        return "[Task ID: " + id + ", Title: " + title + ", Description: " + description + ", Due Date: " + dueDate
                + ", is Completed: " + isCompleted + "]";
    }



}
