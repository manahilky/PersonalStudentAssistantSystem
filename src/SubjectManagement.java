import java.util.ArrayList;
import java.util.Scanner;

public class SubjectManagement {

    private ArrayList<String> subjects;

    // Constructor
    public SubjectManagement() {
        subjects = new ArrayList<>();
    }

    // Add Subject
    public void addSubject(String subjectName, String teacherName) {

        String subject = subjectName + " | Teacher: " + teacherName;
        subjects.add(subject);

        System.out.println("Subject added successfully!");
    }

    // View Subjects
    public void viewSubjects() {

        if (subjects.isEmpty()) {
            System.out.println("No subjects added yet.");
        } else {

            System.out.println("\n--- YOUR SUBJECTS ---");

            for (int i = 0; i < subjects.size(); i++) {
                System.out.println((i + 1) + ". " + subjects.get(i));
            }
        }
    }

    // Edit Subject
    public void editSubject(Scanner input) {

        if (subjects.isEmpty()) {
            System.out.println("No subjects to edit.");
            return;
        }

        viewSubjects();

        System.out.print("Enter subject number to edit: ");
        int number = input.nextInt();
        input.nextLine();

        if (number < 1 || number > subjects.size()) {
            System.out.println("Invalid subject number!");
            return;
        }

        String[] details = subjects.get(number - 1)
                .split(" \\| Teacher: ", 2);

        String subjectName = details[0];
        String teacherName = details[1];

        System.out.println("1. Edit Subject Name");
        System.out.println("2. Edit Teacher Name");
        System.out.println("3. Edit Both");

        System.out.print("Enter choice: ");
        int choice = input.nextInt();
        input.nextLine();

        if (choice == 1 || choice == 3) {
            System.out.print("Enter new subject name: ");
            subjectName = input.nextLine();
        }

        if (choice == 2 || choice == 3) {
            System.out.print("Enter new teacher name: ");
            teacherName = input.nextLine();
        }

        if (choice >= 1 && choice <= 3) {
            subjects.set(number - 1,
                    subjectName + " | Teacher: " + teacherName);

            System.out.println("Subject updated successfully!");
        } else {
            System.out.println("Invalid choice!");
        }
    }

    // Delete Subject
    public void deleteSubject(Scanner input) {

        if (subjects.isEmpty()) {
            System.out.println("No subjects to delete.");
            return;
        }

        viewSubjects();

        System.out.print("Enter subject number to delete: ");
        int number = input.nextInt();
        input.nextLine();

        if (number >= 1 && number <= subjects.size()) {
            subjects.remove(number - 1);
            System.out.println("Subject deleted successfully!");
        } else {
            System.out.println("Invalid subject number!");
        }
    }

    // Subject Management Menu
    public void manageSubjects(Scanner input) {

        int choice;

        do {
            System.out.println("\n--- SUBJECT MANAGEMENT ---");
            System.out.println("1. Add Subject");
            System.out.println("2. View Subjects");
            System.out.println("3. Edit Subject");
            System.out.println("4. Delete Subject");
            System.out.println("0. Main Menu");

            System.out.print("Enter choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter subject name: ");
                    String subjectName = input.nextLine();

                    System.out.print("Enter teacher name: ");
                    String teacherName = input.nextLine();

                    addSubject(subjectName, teacherName);
                    break;

                case 2:
                    viewSubjects();
                    break;

                case 3:
                    editSubject(input);
                    break;

                case 4:
                    deleteSubject(input);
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