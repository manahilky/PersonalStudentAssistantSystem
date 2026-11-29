import java.util.ArrayList;
import java.util.Scanner;

public class ToDoApp {

    private static class Task {
        String title;
        boolean completed;

        Task(String title) {
            this.title = title;
            this.completed = false;
        }

        @Override
        public String toString() {
            return (completed ? "[X] " : "[ ] ") + title;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Task> tasks = new ArrayList<>();
        int choice = -1;

        while (choice != 0) {
            printMenu();
            System.out.print("Choose an option: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid number.\n");
                scanner.nextLine(); // discard invalid token
                continue;
            }

            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addTask(scanner, tasks);
                case 2 -> viewTasks(tasks);
                case 3 -> toggleTask(scanner, tasks);
                case 4 -> deleteTask(scanner, tasks);
                case 0 -> System.out.println("Exiting To-Do List. Goodbye!");
                default -> System.out.println("Invalid option. Try again.\n");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("=== TO-DO LIST ===");
        System.out.println("1. Add task");
        System.out.println("2. View tasks");
        System.out.println("3. Toggle complete/incomplete");
        System.out.println("4. Delete task");
        System.out.println("0. Exit");
    }

    private static void addTask(Scanner scanner, ArrayList<Task> tasks) {
        System.out.print("Enter task description: ");
        String title = scanner.nextLine().trim();
        if (title.isEmpty()) {
            System.out.println("Task cannot be empty.\n");
            return;
        }
        tasks.add(new Task(title));
        System.out.println("Task added.\n");
    }

    private static void viewTasks(ArrayList<Task> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("No tasks in your list.\n");
            return;
        }
        System.out.println("\nYour Tasks:");
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
        System.out.println();
    }

    private static void toggleTask(Scanner scanner, ArrayList<Task> tasks) {
        viewTasks(tasks);
        if (tasks.isEmpty()) return;

        int index = readTaskIndex(scanner, tasks.size(), "Enter task number to toggle: ");
        if (index != -1) {
            Task task = tasks.get(index);
            task.completed = !task.completed;
            System.out.println("Updated status for: " + task.title + "\n");
        }
    }

    private static void deleteTask(Scanner scanner, ArrayList<Task> tasks) {
        viewTasks(tasks);
        if (tasks.isEmpty()) return;

        int index = readTaskIndex(scanner, tasks.size(), "Enter task number to delete: ");
        if (index != -1) {
            Task removed = tasks.remove(index);
            System.out.println("Deleted: " + removed.title + "\n");
        }
    }

    private static int readTaskIndex(Scanner scanner, int size, String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid number.\n");
            scanner.nextLine();
            return -1;
        }
        int num = scanner.nextInt();
        scanner.nextLine();
        if (num < 1 || num > size) {
            System.out.println("Task number out of range.\n");
            return -1;
        }
        return num - 1;
    }
}