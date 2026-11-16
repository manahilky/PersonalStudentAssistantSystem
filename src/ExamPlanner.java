import java.util.ArrayList;
import java.util.Scanner;

// Exam Class
class Exam {

    private String subject;
    private String date;
    private String time;
    private String room;
    private String status;
    private String priority;
    private int totalTopics;
    private int completedTopics;

    // Constructor
    public Exam(String subject, String date, String time, String room) {

        this.subject = subject;
        this.date = date;
        this.time = time;
        this.room = room;
        this.status = "Not Started";
        this.priority = "Medium";
        this.totalTopics = 0;
        this.completedTopics = 0;
    }

    // Getter
    public String getSubject() {
        return subject;
    }

    // Setters
    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public void setRoom(String room) {
        this.room = room;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public void setSyllabus(int total, int completed) {
        totalTopics = total;
        completedTopics = completed;
    }

    // Display Exam
    public void displayExam() {

        System.out.println("Subject: " + subject);
        System.out.println("Date: " + date);
        System.out.println("Time: " + time);
        System.out.println("Room: " + room);
        System.out.println("Preparation: " + status);
        System.out.println("Priority: " + priority);
        System.out.println("Syllabus: " + completedTopics
                + "/" + totalTopics + " topics completed");
    }
}


// Exam Planner Class
public class ExamPlanner {

    private ArrayList<Exam> exams;

    // Constructor
    public ExamPlanner() {
        exams = new ArrayList<>();
    }

    // 1. Add Exam
    public void addExam(Scanner input) {

        System.out.print("Enter subject name: ");
        String subject = input.nextLine();

        System.out.print("Enter exam date: ");
        String date = input.nextLine();

        System.out.print("Enter exam time: ");
        String time = input.nextLine();

        System.out.print("Enter exam room: ");
        String room = input.nextLine();

        Exam exam = new Exam(subject, date, time, room);

        exams.add(exam);

        System.out.println("Exam added successfully!");
    }

    // 2. View Exams
    public void viewExams() {

        if (exams.isEmpty()) {
            System.out.println("No exams added yet.");
            return;
        }

        System.out.println("\n--- EXAM SCHEDULE ---");

        for (int i = 0; i < exams.size(); i++) {

            System.out.println("\nExam Number: " + (i + 1));

            exams.get(i).displayExam();
        }
    }

    // Select Exam
    private Exam selectExam(Scanner input) {

        if (exams.isEmpty()) {
            System.out.println("No exams available.");
            return null;
        }

        viewExams();

        System.out.print("\nEnter exam number: ");
        int number = input.nextInt();
        input.nextLine();

        if (number < 1 || number > exams.size()) {
            System.out.println("Invalid exam number!");
            return null;
        }

        return exams.get(number - 1);
    }

    // 3. Edit Exam
    public void editExam(Scanner input) {

        Exam exam = selectExam(input);

        if (exam == null) {
            return;
        }

        System.out.print("Enter new subject: ");
        exam.setSubject(input.nextLine());

        System.out.print("Enter new date: ");
        exam.setDate(input.nextLine());

        System.out.print("Enter new time: ");
        exam.setTime(input.nextLine());

        System.out.print("Enter new room: ");
        exam.setRoom(input.nextLine());

        System.out.println("Exam updated successfully!");
    }

    // 4. Delete Exam
    public void deleteExam(Scanner input) {

        Exam exam = selectExam(input);

        if (exam != null) {
            exams.remove(exam);
            System.out.println("Exam deleted successfully!");
        }
    }

    // 5. Preparation Status
    public void updateStatus(Scanner input) {

        Exam exam = selectExam(input);

        if (exam == null) {
            return;
        }

        System.out.println("1. Not Started");
        System.out.println("2. In Progress");
        System.out.println("3. Prepared");

        System.out.print("Choose status: ");
        int choice = input.nextInt();
        input.nextLine();

        if (choice == 1) {
            exam.setStatus("Not Started");
        } else if (choice == 2) {
            exam.setStatus("In Progress");
        } else if (choice == 3) {
            exam.setStatus("Prepared");
        } else {
            System.out.println("Invalid choice!");
            return;
        }

        System.out.println("Status updated successfully!");
    }

    // 6. Exam Priority
    public void updatePriority(Scanner input) {

        Exam exam = selectExam(input);

        if (exam == null) {
            return;
        }

        System.out.println("1. High");
        System.out.println("2. Medium");
        System.out.println("3. Low");

        System.out.print("Choose priority: ");
        int choice = input.nextInt();
        input.nextLine();

        if (choice == 1) {
            exam.setPriority("High");
        } else if (choice == 2) {
            exam.setPriority("Medium");
        } else if (choice == 3) {
            exam.setPriority("Low");
        } else {
            System.out.println("Invalid choice!");
            return;
        }

        System.out.println("Priority updated successfully!");
    }

    // 7. Syllabus Tracker
    public void updateSyllabus(Scanner input) {

        Exam exam = selectExam(input);

        if (exam == null) {
            return;
        }

        System.out.print("Enter total topics: ");
        int total = input.nextInt();

        System.out.print("Enter completed topics: ");
        int completed = input.nextInt();
        input.nextLine();

        if (total < 0 || completed < 0 || completed > total) {
            System.out.println("Invalid topic numbers!");
            return;
        }

        exam.setSyllabus(total, completed);

        System.out.println("Syllabus updated successfully!");
    }

    // 8. Search Exam
    public void searchExam(Scanner input) {

        if (exams.isEmpty()) {
            System.out.println("No exams available to search.");
            return;
        }

        System.out.print("Enter subject name to search: ");
        String name = input.nextLine();

        boolean found = false;

        for (int i = 0; i < exams.size(); i++) {

            if (exams.get(i).getSubject().equalsIgnoreCase(name)) {

                System.out.println("\nExam Found:");
                exams.get(i).displayExam();

                found = true;
            }
        }

        if (!found) {
            System.out.println("Exam not found!");
        }
    }

    // Exam Planner Menu
    public void manageExams(Scanner input) {

        int choice;

        do {
            System.out.println("\n--- EXAM PLANNER ---");
            System.out.println("1. Add Exam");
            System.out.println("2. View Exams");
            System.out.println("3. Edit Exam");
            System.out.println("4. Delete Exam");
            System.out.println("5. Update Preparation Status");
            System.out.println("6. Update Exam Priority");
            System.out.println("7. Update Syllabus");
            System.out.println("8. Search Exam");
            System.out.println("0. Main Menu");

            System.out.print("\nEnter choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    addExam(input);
                    break;

                case 2:
                    viewExams();
                    break;

                case 3:
                    editExam(input);
                    break;

                case 4:
                    deleteExam(input);
                    break;

                case 5:
                    updateStatus(input);
                    break;

                case 6:
                    updatePriority(input);
                    break;

                case 7:
                    updateSyllabus(input);
                    break;

                case 8:
                    searchExam(input);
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