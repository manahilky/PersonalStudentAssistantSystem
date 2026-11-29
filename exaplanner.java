 import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ExamPlanner {
    static class Exam {
        String subject;
        String date;
        String topics;

        Exam(String subject, String date, String topics) {
            this.subject = subject;
            this.date = date;
            this.topics = topics;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Exam> exams = new ArrayList<>();

        while (true) {
            System.out.println("\n=== Exam Planner ===");
            System.out.println("1. Add Exam");
            System.out.println("2. View Exams");
            System.out.println("3. Exit");
            System.out.print("Choice: ");
            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                System.out.print("Subject: ");
                String subject = scanner.nextLine();
                System.out.print("Date (e.g., 2026-12-15): ");
                String date = scanner.nextLine();
                System.out.print("Topics: ");
                String topics = scanner.nextLine();
                exams.add(new Exam(subject, date, topics));
                System.out.println("Exam added.");
            } else if (choice.equals("2")) {
                if (exams.isEmpty()) {
                    System.out.println("No exams planned.");
                } else {
                    for (int i = 0; i < exams.size(); i++) {
                        Exam e = exams.get(i);
                        System.out.printf("%d. [%s] %s - Topics: %s%n", i + 1, e.date, e.subject, e.topics);
                    }
                }
            } else if (choice.equals("3")) {
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
        scanner.close();
    }
}