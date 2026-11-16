public class StudentProfile {

    // Private variables (Encapsulation)
    private String studentName;
    private String university;
    private String semester;

    // Constructor
    public StudentProfile(String studentName,
                          String university,
                          String semester) {

        this.studentName = studentName;
        this.university = university;
        this.semester = semester;
    }

    // Getter methods
    public String getStudentName() {
        return studentName;
    }

    public String getUniversity() {
        return university;
    }

    public String getSemester() {
        return semester;
    }

    // Setter methods
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setUniversity(String university) {
        this.university = university;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    // Display profile
    public void displayProfile() {

        System.out.println("Student Name: " + studentName);
        System.out.println("University: " + university);
        System.out.println("Semester: " + semester);
    }
}
    

