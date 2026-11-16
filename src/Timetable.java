
import java.util.ArrayList;
import java.util.Scanner;

public class Timetable {

    private ArrayList<String> schedule;

    // Constructor
    public Timetable() {
        schedule = new ArrayList<>();
    }

    // Add Timetable Entry
    public void addEntry(Scanner input) {

        System.out.print("Enter day: ");
        String day = input.nextLine();

        System.out.print("Enter subject name: ");
        String subject = input.nextLine();

        System.out.print("Enter class time: ");
        String time = input.nextLine();

        System.out.print("Enter classroom: ");
        String room = input.nextLine();

        schedule.add(day + " | " + subject + " | "
                + time + " | " + room);

        System.out.println("Timetable entry added successfully!");
    }

    // View Timetable
    public void viewTimetable() {

        if (schedule.isEmpty()) {
            System.out.println("No timetable entries yet.");
            return;
        }

        System.out.println("\n--- YOUR TIMETABLE ---");

        for (int i = 0; i < schedule.size(); i++) {
            System.out.println((i + 1) + ". " + schedule.get(i));
        }
    }

    // Edit Timetable Entry
    public void editEntry(Scanner input) {

        if (schedule.isEmpty()) {
            System.out.println("No entries to edit.");
            return;
        }

        viewTimetable();

        System.out.print("Enter entry number to edit: ");
        int number = input.nextInt();
        input.nextLine();

        if (number < 1 || number > schedule.size()) {
            System.out.println("Invalid entry number!");
            return;
        }

        addEditedEntry(input, number);
    }

    private void addEditedEntry(Scanner input, int number) {

        System.out.print("Enter new day: ");
        String day = input.nextLine();

        System.out.print("Enter new subject: ");
        String subject = input.nextLine();

        System.out.print("Enter new time: ");
        String time = input.nextLine();

        System.out.print("Enter new classroom: ");
        String room = input.nextLine();

        schedule.set(number - 1,
                day + " | " + subject + " | " + time + " | " + room);

        System.out.println("Timetable updated successfully!");
    }

    // Delete Timetable Entry
    public void deleteEntry(Scanner input) {

        if (schedule.isEmpty()) {
            System.out.println("No entries to delete.");
            return;
        }

        viewTimetable();

        System.out.print("Enter entry number to delete: ");
        int number = input.nextInt();
        input.nextLine();

        if (number >= 1 && number <= schedule.size()) {
            schedule.remove(number - 1);
            System.out.println("Entry deleted successfully!");
        } else {
            System.out.println("Invalid entry number!");
        }
    }

    // Timetable Menu
    public void manageTimetable(Scanner input) {

        int choice;

        do {
            System.out.println("\n--- TIMETABLE MANAGEMENT ---");
            System.out.println("1. Add Entry");
            System.out.println("2. View Timetable");
            System.out.println("3. Edit Entry");
            System.out.println("4. Delete Entry");
            System.out.println("0. Main Menu");

            System.out.print("Enter choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    addEntry(input);
                    break;

                case 2:
                    viewTimetable();
                    break;

                case 3:
                    editEntry(input);
                    break;

                case 4:
                    deleteEntry(input);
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