package services;
import java.util.ArrayList;
import java.util.List;
public class taskManager {
    private List<models.Task> tasks;

    public taskManager() {
        this.tasks = new ArrayList<>();
    }

    public List<models.Task> getAllTasks() {
        return tasks;
    }

    public void addTask(models.Task task) {
        tasks.add(task);
    }

    public models.Task getTaskById(int id) {
        for (models.Task task : tasks) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }
    public boolean isIdTaken(int id){
        return tasks.stream().anyMatch(task -> task.getId() == id);
    }

    public List<models.Task> getIncompleteTasks(){
        return tasks.stream().filter(task -> !task.getIsCompleted()).toList();
    }
    public List<models.Task> getCompletedTasks(){
        return tasks.stream().filter(models.Task::getIsCompleted).toList();
    }
    public void deleteAllTasks(){
        tasks.clear();
    }
    public void deleteTask(int id){
        tasks.removeIf(task -> task.getId() == id);
    }
    
    


    
}
