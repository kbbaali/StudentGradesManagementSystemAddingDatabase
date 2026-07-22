import java.util.ArrayList;
/**
 * Controls the business logic of the Student Grades Management System.
 *
 * This class connects the GUI layer with the database layer and
 * provides operations for managing students.
 */
public class StudentManager {

    private StudentDAO studentDAO;
    /**
     * Creates a StudentManager using the selected database file.
     *
     * @param databasePath path to the SQLite database file
     */

    public StudentManager(String databasePath) {

        DatabaseManager databaseManager =
                new DatabaseManager(databasePath);

        studentDAO =
                new StudentDAO(databaseManager);
    }


    /**
     * Return all students from database
     */
    public ArrayList<Student> getStudents() {

        return studentDAO.getAllStudents();

    }


    /**
     * Adds a student to the system.
     *
     * @param student student object to add
     * @return true if the student was added successfully
     */
    public boolean addStudent(Student student) {

        if (findStudent(student.getId()) != null) {
            return false;
        }

        return studentDAO.insertStudent(student);

    }


    /**
     * Finds a student by ID.
     *
     * @param id student ID
     * @return matching student or null
     */
    public Student findStudent(int id) {

        return studentDAO.getStudentById(id);

    }

    /**
     * Removes a student from the database.
     *
     * @param id student ID to remove
     * @return true if deletion succeeded
     */
    public boolean deleteStudent(int id) {

        return studentDAO.deleteStudent(id);

    }


    /**
     * Update Student
     */
    public boolean updateStudent(int id,
                                 String name,
                                 String course,
                                 double assignment,
                                 double exam,
                                 double attendance) {


        Student student = new Student(
                id,
                name,
                course,
                assignment,
                exam,
                attendance
        );


        return studentDAO.updateStudent(student);

    }


    /**
     * Calculate Grade
     */
    public String calculateGrade(int id) {


        Student student = findStudent(id);


        if(student == null){

            return "Student not found.";

        }


        double grade = student.calculateFinalGrade();


        return String.format(
                "Student: %s%nFinal Grade: %.2f%nLetter Grade: %s",
                student.getName(),
                grade,
                student.getLetterGrade()
        );

    }

}