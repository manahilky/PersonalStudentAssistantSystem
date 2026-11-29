import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class GPAcalculator {

    static class Course {
        private final String name;
        private final double credits;
        private final String letterGrade;
        private final double gradePoints;

        public Course(String name, double credits, String letterGrade, double gradePoints) {
            this.name = name;
            this.credits = credits;
            this.letterGrade = letterGrade;
            this.gradePoints = gradePoints;
        }

        public double getCredits() {
            return credits;
        }

        public double getQualityPoints() {
            return credits * gradePoints;
        }

        @Override
        public String toString() {
            return String.format(Locale.US, "%-24s | Credits: %4.1f | Grade: %-2s | QP: %6.2f",
                    name, credits, letterGrade, getQualityPoints());
        }
    }

    private static Double gradeToPoints(String grade) {
        return switch (grade.trim().toUpperCase(Locale.US)) {
            case "A+", "A" -> 4.0;
            case "A-" -> 3.7;
            case "B+" -> 3.3;
            case "B" -> 3.0;
            case "B-" -> 2.7;
            case "C+" -> 2.3;
            case "C" -> 2.0;
            case "C-" -> 1.7;
            case "D+" -> 1.3;
            case "D" -> 1.0;
            case "F" -> 0.0;
            default -> null;
        };
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Course> courses = new ArrayList<>();

        System.out.println("=== GPA Calculator (4.0 Scale) ===");
        System.out.print("How many courses do you want to enter? ");

        int count;
        try {
            count = Integer.parseInt(scanner.nextLine().trim());
            if (count <= 0) {
                System.out.println("Course count must be greater than 0.");
                scanner.close();
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid number entered.");
            scanner.close();
            return;
        }

        for (int i = 1; i <= count; i++) {
            System.out.println("\n--- Course " + i + " ---");
            System.out.print("Course name: ");
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                name = "Course " + i;
            }

            double credits;
            while (true) {
                System.out.print("Credit hours: ");
                try {
                    credits = Double.parseDouble(scanner.nextLine().trim());
                    if (credits > 0) {
                        break;
                    }
                    System.out.println("Credit hours must be greater than 0.");
                } catch (NumberFormatException e) {
                    System.out.println("Enter a valid number for credits (e.g., 3 or 3.5).");
                }
            }

            Double points;
            String normalizedGrade;
            while (true) {
                System.out.print("Letter grade (A+, A, A-, B+, B, B-, C+, C, C-, D+, D, F): ");
                normalizedGrade = scanner.nextLine().trim().toUpperCase(Locale.US);
                points = gradeToPoints(normalizedGrade);
                if (points != null) {
                    break;
                }
                System.out.println("Invalid grade. Try again.");
            }

            courses.add(new Course(name, credits, normalizedGrade, points));
        }

        double totalCredits = 0.0;
        double totalQualityPoints = 0.0;

        System.out.println("\n=== Course Summary ===");
        for (Course course : courses) {
            System.out.println(course);
            totalCredits += course.getCredits();
            totalQualityPoints += course.getQualityPoints();
        }

        double gpa = totalQualityPoints / totalCredits;
        System.out.println("------------------------------------------------------------");
        System.out.printf(Locale.US, "Total Credits: %.2f%n", totalCredits);
        System.out.printf(Locale.US, "Total Quality Points: %.2f%n", totalQualityPoints);
        System.out.printf(Locale.US, "Semester GPA: %.2f%n", gpa);

        scanner.close();
    }
}