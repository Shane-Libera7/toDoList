package UI;
import services.taskManager;
import java.util.Scanner;
import java.time.LocalDate;


import models.Task;
public class consoleUI {
    public Scanner scanner;
    public consoleUI() {
        scanner = new Scanner(System.in);
        taskManager taskManager = new taskManager(null);
        while (true){
            System.out.println("MENU");
            System.out.println("1: View All Tasks");
            System.out.println("2: Add Task");
            System.out.println("3: Remove Task");
            System.out.println("4: Update Task");
            System.out.println("5: Get Incomplete Tasks");
            System.out.println("6: Get Complete Tasks");
            System.out.println("7: Clear all tasks");
            System.out.println("Enter a number to continue or enter 0 to exit");
            Integer choice = scanner.nextInt();
            if (choice == 0){
               break;
            } else if (choice == 1) {
                taskManager.getAllTasks();
            } else if (choice == 2){
                //prompts for input of task
                System.out.println("Please enter the title of the task");
                String title = scanner.nextLine();
                System.out.println("Please enter the date in the format 'DD-MM-YYYY'");
                LocalDate dueDate = LocalDate.parse(scanner.nextLine());
                System.out.println("Please enter the description");
                String description = scanner.nextLine();
                boolean isCompleted = false;
                int numberOfTasks = taskManager.getAllTasks().size();
                int id = numberOfTasks++;
                models.Task task = new Task(id, title, description, dueDate, isCompleted);
                taskManager.addTask(task);
                return;
            }
            else if (choice == 3){
                taskManager.getAllTasks();
                System.out.println("Please enter the ID of the task you wish to remove");
                int id = scanner.nextInt();
                taskManager.deleteTask(id);
            } else if (choice == 4){
                taskManager.getIncompleteTasks();
            } else if (choice == 5){
                taskManager.getCompletedTasks();
            } else if (choice == 6){
                taskManager.getCompletedTasks();
            } else if (choice == 7){
                taskManager.deleteAllTasks();
            } else {
                System.out.println("Incorrect input, please enter a number from 1-7");
                return;
            }
        }

    }
}
