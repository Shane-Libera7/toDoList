package UI;
import services.taskManager;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import models.Task;
public class consoleUI {
    public Scanner scanner;
    public consoleUI() {
        scanner = new Scanner(System.in);
        taskManager taskManager = new taskManager();
        while (true){
            System.out.println("MENU");
            System.out.println("1: View All Tasks");
            System.out.println("2: Add Task");
            System.out.println("3: Remove Task");
            System.out.println("4: Update Task");
            System.out.println("5: Get Incomplete Tasks");
            System.out.println("6: Get Complete Tasks");
            System.out.println("7: Clear all tasks");
            System.out.println("8. Set task as complete");
            System.out.println("Enter a number to continue or enter 0 to exit");
            int choice = Integer.parseInt(scanner.nextLine());
            if (choice == 0){
               break;
            } else if (choice == 1) {
                System.out.println(taskManager.getAllTasks());
            } else if (choice == 2){
                //prompts for input of task
                System.out.println("Please enter the title of the task");
                String title = scanner.nextLine();

                // Formatting the date into desired way 
                System.out.println("Please enter the date in the format 'DD-MM-YYYY'");
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
                String dateInput = scanner.nextLine();
                LocalDate dueDate = LocalDate.parse(dateInput, formatter);
                System.out.println("Please enter the description");
                String description = scanner.nextLine();
                boolean isCompleted = false;
                int numberOfTasks = taskManager.getAllTasks().size();
                int id = numberOfTasks++;
                models.Task task = new Task(id, title, description, dueDate, isCompleted);
                taskManager.addTask(task);
                System.out.println("Task has been successfully added");
                
            }
            else if (choice == 3){
                taskManager.getAllTasks();
                System.out.println(taskManager.getAllTasks());
                System.out.println("Please enter the ID of the task you wish to remove");
                int id = Integer.parseInt(scanner.nextLine());
                taskManager.deleteTask(id);
                System.out.println("Task has been removed.");
            } else if (choice == 4){
                System.out.println(taskManager.getIncompleteTasks());
            } else if (choice == 5){
                System.out.println(taskManager.getCompletedTasks());
            } else if (choice == 6){
                System.out.println(taskManager.getCompletedTasks());
            } else if (choice == 7){
                taskManager.deleteAllTasks();
                System.out.println("Task list is now empty.");
            } else if( choice == 8){
                System.out.println(taskManager.getAllTasks());
                System.out.println("Please enter the ID of the task youy want to set as complete");
                int id = Integer.parseInt(scanner.nextLine());
                models.Task taskToSet = taskManager.getTaskById(id);
                taskToSet.setAsCompleted();
            }
            else {
                System.out.println("Incorrect input, please enter a number from 1-7");
                
            }
        }

    }
}
