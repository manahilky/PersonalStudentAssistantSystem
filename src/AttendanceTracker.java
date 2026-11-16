
import java.util.ArrayList;
import java.util.Scanner;

public class AttendanceTracker {

    private ArrayList<String> attendance;

    // Constructor
    public AttendanceTracker() {
        attendance = new ArrayList<>();
    }

    // Mark Attendance
    public void markAttendance(Scanner input) {

        System.out.print("Enter subject name: ");
        String subject = input.nextLine();

        System.out.print("Enter date: ");
        String date = input.nextLine();

        System.out.println("1. Present");
        System.out.println("2. Absent");

        System.out.print("Enter attendance status: ");
        int choice = input.nextInt();
        input.nextLine();

        String status;

        if (choice == 1) {
            status = "Present";
        } else if (choice == 2) {
            status = "Absent";
        } else {
            System.out.println("Invalid choice!");
            return;
        }

        attendance.add(subject + " | " + date + " | " + status);

        System.out.println("Attendance marked successfully!");
    }

    // View Attendance
    public void viewAttendance() {

        if (attendance.isEmpty()) {
            System.out.println("No attendance records yet.");
            return;
        }

        System.out.println("\n--- ATTENDANCE RECORDS ---");

        for (int i = 0; i < attendance.size(); i++) {
            System.out.println((i + 1) + ". " + attendance.get(i));
        }
    }

    // Edit Attendance
    public void editAttendance(Scanner input) {

        if (attendance.isEmpty()) {
            System.out.println("No records to edit.");
            return;
        }

        viewAttendance();

        System.out.print("Enter record number to edit: ");
        int number = input.nextInt();
        input.nextLine();

        if (number < 1 || number > attendance.size()) {
            System.out.println("Invalid record number!");
            return;
        }

        markAttendanceForEdit(input, number);
    }

    private void markAttendanceForEdit(Scanner input, int number) {

        System.out.print("Enter new subject name: ");
        String subject = input.nextLine();

        System.out.print("Enter new date: ");
        String date = input.nextLine();

        System.out.println("1. Present");
        System.out.println("2. Absent");

        System.out.print("Enter new status: ");
        int choice = input.nextInt();
        input.nextLine();

        String status;

        if (choice == 1) {
            status = "Present";
        } else if (choice == 2) {
            status = "Absent";
        } else {
            System.out.println("Invalid choice!");
            return;
        }

        attendance.set(number - 1,
                subject + " | " + date + " | " + status);

        System.out.println("Attendance updated successfully!");
    }

    // Delete Attendance
    public void deleteAttendance(Scanner input) {

        if (attendance.isEmpty()) {
            System.out.println("No records to delete.");
            return;
        }

        viewAttendance();

        System.out.print("Enter record number to delete: ");
        int number = input.nextInt();
        input.nextLine();

        if (number >= 1 && number <= attendance.size()) {
            attendance.remove(number - 1);
            System.out.println("Attendance record deleted!");
        } else {
            System.out.println("Invalid record number!");
        }
    }

    // Calculate Attendance Percentage
    public void calculatePercentage() {

        if (attendance.isEmpty()) {
            System.out.println("No attendance records available.");
            return;
        }

        int present = 0;

        for (String record : attendance) {
            if (record.endsWith("Present")) {
                present++;
            }
        }

        double percentage =
                (present * 100.0) / attendance.size();

        System.out.println("Attendance Percentage: "
                + percentage + "%");
    }

    // Attendance Menu
    public void manageAttendance(Scanner input) {

        int choice;

        do {
            System.out.println("\n--- ATTENDANCE TRACKER ---");
            System.out.println("1. Mark Attendance");
            System.out.println("2. View Attendance");
            System.out.println("3. Edit Attendance");
            System.out.println("4. Delete Attendance");
            System.out.println("5. Calculate Percentage");
            System.out.println("0. Main Menu");

            System.out.print("Enter choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    markAttendance(input);
                    break;

                case 2:
                    viewAttendance();
                    break;

                case 3:
                    editAttendance(input);
                    break;

                case 4:
                    deleteAttendance(input);
                    break;

                case 5:
                    calculatePercentage();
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