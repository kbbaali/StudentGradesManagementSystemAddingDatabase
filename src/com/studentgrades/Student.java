/**
 * Represents a student record in the Student Grades Management System.
 *
 * A student contains identification information, course information,
 * and grade information including assignment, exam, and attendance scores.
 */
public class Student {

    private int id;
    private String name;
    private String course;
    private double assignmentGrade;
    private double examGrade;
    private double attendance;

    /**
     * Creates a new student object.
     *
     * @param id student identification number
     * @param name student name
     * @param course course name
     * @param assignmentGrade assignment grade
     * @param examGrade exam grade
     * @param attendance attendance grade
     */
    public Student(int id, String name, String course,
                   double assignmentGrade,
                   double examGrade,
                   double attendance) {

        this.id = id;
        this.name = name;
        this.course = course;
        this.assignmentGrade = assignmentGrade;
        this.examGrade = examGrade;
        this.attendance = attendance;
    }

    /**
     * Gets the student's ID.
     *
     * @return student ID
     */

    public int getId() {
        return id;
    }
    /**
     * Gets the student's name.
     *
     * @return student name
     */
    public String getName() {
        return name;
    }
    /**
     * Gets the student's course.
     *
     * @return course name
     */
    public String getCourse() {
        return course;
    }

    public double getAssignmentGrade() {
        return assignmentGrade;
    }

    public double getExamGrade() {
        return examGrade;
    }

    public double getAttendance() {
        return attendance;
    }

    // Setters

    public void setName(String name) {
        this.name = name;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void setAssignmentGrade(double assignmentGrade) {
        this.assignmentGrade = assignmentGrade;
    }

    public void setExamGrade(double examGrade) {
        this.examGrade = examGrade;
    }

    public void setAttendance(double attendance) {
        this.attendance = attendance;
    }

    /**
     * Calculate Final Grade
     * Assignment = 40%
     * Exam = 50%
     * Attendance = 10%
     */
    public double calculateFinalGrade() {

        return assignmentGrade * 0.40
                + examGrade * 0.50
                + attendance * 0.10;
    }

    /**
     * Return Letter Grade
     */
    public String getLetterGrade() {

        double grade = calculateFinalGrade();

        if (grade >= 90)
            return "A";

        else if (grade >= 80)
            return "B";

        else if (grade >= 70)
            return "C";

        else if (grade >= 60)
            return "D";

        else
            return "F";
    }

    /**
     * Save to File
     */
    @Override
    public String toString() {

        return id + ","
                + name + ","
                + course + ","
                + assignmentGrade + ","
                + examGrade + ","
                + attendance;
    }
}