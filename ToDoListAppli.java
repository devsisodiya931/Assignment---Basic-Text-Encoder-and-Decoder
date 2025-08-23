import java.util.ArrayList;
import java.util.Scanner;

public class ToDoListAppli {

    // Data structures to store tasks and their completion status
    private static ArrayList<String> tasks = new ArrayList<>();
    private static ArrayList<Boolean> isCompleted = new ArrayList<>();

    // Method to add a task
    public static void addTask(String task) {
        // Prevent empty input
        if (task.trim().isEmpty()) {
            System.out.println("Task cannot be empty!");
            return;
        }

        // Format: first letter uppercase, rest lowercase
        if (task.length() > 1) {
            task = task.substring(0, 1).toUpperCase() + task.substring(1).toLowerCase();
        } else {
            task = task.toUpperCase();
        }

        tasks.add(task);
        isCompleted.add(false); // default: not completed
        System.out.println("Task added successfully!");
    }

    // Method to delete a task
    public static void deleteTask(int index) {
        if (index >= 0 && index < tasks.size()) {
            tasks.remove(index);
            isCompleted.remove(index);
            System.out.println("Task deleted successfully!");
        } else {
            System.out.println("Invalid task index!");
        }
    }

    // Method to display all tasks
    public static void displayTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available!");
            return;
        }
        System.out.println("\n📌 To-Do List:");
        for (int i = 0; i < tasks.size(); i++) {
            String status = (isCompleted.get(i)) ? "[Completed]" : "[Pending]";
            System.out.println((i + 1) + ". " + tasks.get(i) + " " + status);
        }
    }

    // Method to mark a task as complete
    public static void markTaskAsComplete(int index) {
        if (index >= 0 && index < tasks.size()) {
            isCompleted.set(index, true);
            System.out.println("Task marked as completed!");
        } else {
            System.out.println("Invalid task index!");
        }
    }

    // Main method (Menu driven program)
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== TO-DO LIST MENU =====");
            System.out.println("1. Add Task");
            System.out.println("2. Delete Task");
            System.out.println("3. Display Tasks");
            System.out.println("4. Mark Task as Complete");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter task: ");
                    String task = sc.nextLine();
                    addTask(task);
                    break;
                case 2:
                    System.out.print("Enter task number to delete: ");
                    int delIndex = sc.nextInt() - 1;
                    deleteTask(delIndex);
                    break;
                case 3:
                    displayTasks();
                    break;
                case 4:
                    System.out.print("Enter task number to mark complete: ");
                    int compIndex = sc.nextInt() - 1;
                    markTaskAsComplete(compIndex);
                    break;
                case 5:
                    System.out.println("Exiting program... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice, try again!");
            }
        } while (choice != 5);

        sc.close();
    }
}
