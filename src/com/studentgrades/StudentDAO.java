import java.sql.*;
import java.util.ArrayList;
/**
 * Provides database operations for Student objects.
 *
 * This class handles adding, retrieving, updating, and deleting
 * student records from the SQLite database.
 */
public class StudentDAO {

    private DatabaseManager databaseManager;

    /**
     * Creates a StudentDAO object using a database manager.
     *
     * @param databaseManager database connection manager
     */
    public StudentDAO(DatabaseManager databaseManager) {

        this.databaseManager = databaseManager;

    }


    /**
     * Inserts a new student record into the database.
     *
     * @param student student object to insert
     * @return true if the student was successfully added
     */
    public boolean insertStudent(Student student) {

        String sql =
                "INSERT INTO students(id, name, course, assignmentGrade, examGrade, attendance) VALUES(?,?,?,?,?,?)";


        try (Connection conn = databaseManager.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {


            pstmt.setInt(1, student.getId());
            pstmt.setString(2, student.getName());
            pstmt.setString(3, student.getCourse());
            pstmt.setDouble(4, student.getAssignmentGrade());
            pstmt.setDouble(5, student.getExamGrade());
            pstmt.setDouble(6, student.getAttendance());


            pstmt.executeUpdate();

            return true;


        } catch(SQLException e) {

            e.printStackTrace();

            return false;

        }

    }



    /**
     * Retrieves all students stored in the database.
     *
     * @return list of student records
     */
    public ArrayList<Student> getAllStudents() {


        ArrayList<Student> students = new ArrayList<>();


        String sql = "SELECT * FROM students";


        try(Connection conn = databaseManager.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery()) {



            while(rs.next()) {


                students.add(new Student(

                        rs.getInt("id"),

                        rs.getString("name"),

                        rs.getString("course"),

                        rs.getDouble("assignmentGrade"),

                        rs.getDouble("examGrade"),

                        rs.getDouble("attendance")

                ));


            }


        } catch(SQLException e) {

            e.printStackTrace();

        }


        return students;

    }




    /**
     * Searches for a student using the student ID.
     *
     * @param id student ID to search for
     * @return student object if found, otherwise null
     */
    public Student getStudentById(int id) {


        String sql =
                "SELECT * FROM students WHERE id=?";


        try(Connection conn = databaseManager.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {


            pstmt.setInt(1,id);


            ResultSet rs = pstmt.executeQuery();



            if(rs.next()) {


                return new Student(

                        rs.getInt("id"),

                        rs.getString("name"),

                        rs.getString("course"),

                        rs.getDouble("assignmentGrade"),

                        rs.getDouble("examGrade"),

                        rs.getDouble("attendance")

                );


            }


        } catch(SQLException e) {

            e.printStackTrace();

        }


        return null;

    }





    /**
     * Updates an existing student record.
     *
     * @param student updated student information
     * @return true if the update was successful
     */
    public boolean updateStudent(Student student) {


        String sql =
                "UPDATE students SET name=?, course=?, assignmentGrade=?, examGrade=?, attendance=? WHERE id=?";



        try(Connection conn = databaseManager.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {



            pstmt.setString(1, student.getName());

            pstmt.setString(2, student.getCourse());

            pstmt.setDouble(3, student.getAssignmentGrade());

            pstmt.setDouble(4, student.getExamGrade());

            pstmt.setDouble(5, student.getAttendance());

            pstmt.setInt(6, student.getId());



            int rows = pstmt.executeUpdate();



            return rows > 0;



        } catch(SQLException e) {


            e.printStackTrace();

            return false;

        }


    }





    /**
     * Deletes a student record from the database.
     *
     * @param id student ID to delete
     * @return true if the student was deleted
     */
    public boolean deleteStudent(int id) {


        String sql =
                "DELETE FROM students WHERE id=?";



        try(Connection conn = databaseManager.connect();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {



            pstmt.setInt(1,id);



            int rows =
                    pstmt.executeUpdate();



            return rows > 0;



        } catch(SQLException e) {


            e.printStackTrace();

            return false;

        }


    }

}