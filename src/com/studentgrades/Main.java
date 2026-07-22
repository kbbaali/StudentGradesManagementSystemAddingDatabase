import javax.swing.SwingUtilities;
/**
 * Main class used to launch the Student Grades Management System.
 *
 * This class starts the graphical user interface and allows the user
 * to select the SQLite database file when the application begins.
 */
public class Main {
    /**
     * The entry point of the application.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            StudentGUI gui = new StudentGUI();

            gui.setVisible(true);

        });

    }
}
