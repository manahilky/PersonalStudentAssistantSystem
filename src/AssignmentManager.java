import java.util.ArrayList;
import java.util.Scanner;

public class AssignmentManager {

    private ArrayList<String> assignments;

    // Constructor
    public AssignmentManager() {
        assignments = new ArrayList<>();
    }

    // Add Assignment
    public void addAssignment(Scanner input) {

        System.out.print("Enter assignment title: ");
        String title = input.nextLine();

        System.out.print("Enter subject name: ");
        String subject = input.nextLine();

        System.out.print("Enter due date: ");
        String dueDate = input.nextLine();

        String assignment = title + " | " + subject
                + " | Due: " + dueDate + " | Status: Pending";

        assignments.add(assignment);

        System.out.println("Assignment added successfully!");
    }

    // View Assignments
    public void viewAssignments() {

        if (assignments.isEmpty()) {
            System.out.println("No assignments added yet.");
            return;
        }

        System.out.println("\n--- YOUR ASSIGNMENTS ---");

        for (int i = 0; i < assignments.size(); i++) {
            System.out.println((i + 1) + ". " + assignments.get(i));
        }
    }

    // Edit Assignment
    public void editAssignment(Scanner input) {

        if (assignments.isEmpty()) {
            System.out.println("No assignments to edit.");
            return;
        }

        viewAssignments();

        System.out.print("Enter assignment number to edit: ");
        int number = input.nextInt();
        input.nextLine();

        if (number < 1 || number > assignments.size()) {
            System.out.println("Invalid assignment number!");
            return;
        }

        System.out.print("Enter new title: ");
        String title = input.nextLine();

        System.out.print("Enter new subject: ");
        String subject = input.nextLine();

        System.out.print("Enter new due date: ");
        String dueDate = input.nextLine();

        assignments.set(number - 1,
                title + " | " + subject
                + " | Due: " + dueDate + " | Status: Pending");

        System.out.println("Assignment updated successfully!");
    }

    // Mark Assignment as Completed
    public void markCompleted(Scanner input) {

        if (assignments.isEmpty()) {
            System.out.println("No assignments available.");
            return;
        }

        viewAssignments();

        System.out.print("Enter assignment number: ");
        int number = input.nextInt();
        input.nextLine();

        if (number < 1 || number > assignments.size()) {
            System.out.println("Invalid assignment number!");
            return;
        }

        String assignment = assignments.get(number - 1);

        assignment = assignment.replace("Status: Pending",
                "Status: Completed");

        assignments.set(number - 1, assignment);

        System.out.println("Assignment marked as completed!");
    }

    // Delete Assignment
    public void deleteAssignment(Scanner input) {

        if (assignments.isEmpty()) {
            System.out.println("No assignments to delete.");
            return;
        }

        viewAssignments();

        System.out.print("Enter assignment number to delete: ");
        int number = input.nextInt();
        input.nextLine();

        if (number >= 1 && number <= assignments.size()) {
            assignments.remove(number - 1);
            System.out.println("Assignment deleted successfully!");
        } else {
            System.out.println("Invalid assignment number!");
        }
    }

    // Assignment Menu
    public void manageAssignments(Scanner input) {

        int choice;

        do {
            System.out.println("\n--- ASSIGNMENT MANAGER ---");
            System.out.println("1. Add Assignment");
            System.out.println("2. View Assignments");
            System.out.println("3. Edit Assignment");
            System.out.println("4. Mark as Completed");
            System.out.println("5. Delete Assignment");
            System.out.println("0. Main Menu");

            System.out.print("Enter choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    addAssignment(input);
                    break;

                case 2:
                    viewAssignments();
                    break;

                case 3:
                    editAssignment(input);
                    break;

                case 4:
                    markCompleted(input);
                    break;

                case 5:
                    deleteAssignment(input);
                    break;

                case 0:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }
}
