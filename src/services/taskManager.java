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
    public models.Task updateTask(int id, String title, String description, java.time.LocalDate dueDate, boolean isCompleted){

        models.Task task = getTaskById(id);
        if(task != null){
            task.setTitle(title);
            task.setDescription(description);
            task.setDueDate(dueDate);
            task.setCompleted(isCompleted);
        }
        return task;
    }
    
    


    
}
