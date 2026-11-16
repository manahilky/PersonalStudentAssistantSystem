import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        StudentProfile student = new StudentProfile(
            "Manahil",
            "Your University",
            "2nd Semester"
        );

        SubjectManagement subjects = new SubjectManagement();
        Timetable timetable = new Timetable();

        int choice;

        do {
            System.out.println("\n==================================");
            System.out.println(" PERSONAL STUDENT ASSISTANT SYSTEM");
            System.out.println("==================================");

            System.out.println("1. Student Profile");
            System.out.println("2. Subject Management");
            System.out.println("3. Timetable");
            System.out.println("0. Exit");

            System.out.print("\nEnter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    student.displayProfile();
                    break;

                case 2:
                    subjects.manageSubjects(input);
                    break;

                case 3:
                    timetable.manageTimetable(input);
                    break;

                case 0:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        input.close();
    }
}