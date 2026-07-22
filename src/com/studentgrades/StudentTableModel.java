import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;

/**
 * Provides a table model for displaying student information in a JTable.
 *
 * This class connects the student data from StudentManager with the
 * graphical table component used in the Student GUI.
 */
public class StudentTableModel extends AbstractTableModel {


    private StudentManager manager;

    private ArrayList<Student> students;


    private final String[] columns = {

            "ID",
            "Name",
            "Course",
            "Assignment",
            "Exam",
            "Attendance",
            "Final Grade",
            "Letter"

    };


    /**
     * Creates a table model and loads student information.
     *
     * @param manager student manager used to retrieve student records
     */
    public StudentTableModel(StudentManager manager) {

        this.manager = manager;

        this.students = manager.getStudents();

    }


    /**
     * Returns the number of student records displayed in the table.
     *
     * @return number of rows
     */

    @Override
    public int getRowCount() {

        return students.size();

    }

    /**
     * Returns the number of columns in the student table.
     *
     * @return number of columns
     */

    @Override
    public int getColumnCount() {

        return columns.length;

    }

    /**
     * Returns the name of a table column.
     *
     * @param column column index
     * @return column name
     */

    @Override
    public String getColumnName(int column) {

        return columns[column];

    }


    /**
     * Returns the value displayed at a specific table location.
     *
     * @param row row number
     * @param column column number
     * @return value stored in the selected cell
     */

    @Override
    public Object getValueAt(int row, int column) {


        Student student = students.get(row);



        switch(column) {


            case 0:
                return student.getId();


            case 1:
                return student.getName();


            case 2:
                return student.getCourse();


            case 3:
                return student.getAssignmentGrade();


            case 4:
                return student.getExamGrade();


            case 5:
                return student.getAttendance();


            case 6:
                return String.format("%.2f",
                        student.calculateFinalGrade());


            case 7:
                return student.getLetterGrade();


            default:
                return "";

        }

    }


    /**
     * Reloads student information from the database and updates the table.
     */

    public void refresh() {


        students =
                manager.getStudents();


        fireTableDataChanged();

    }


    /**
     * Returns the student object at the selected table row.
     *
     * @param row table row index
     * @return student object
     */


    public Student getStudent(int row) {


        if(row < 0 || row >= students.size()) {

            return null;

        }


        return students.get(row);

    }


}