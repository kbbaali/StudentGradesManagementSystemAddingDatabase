import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 * Manages the connection between the application and the SQLite database.
 *
 * This class creates and maintains the database connection used by
 * the Data Access Object (DAO) classes.
 */
public class DatabaseManager {

    private String databasePath;
    private Connection connection;

    /**
     * Creates a database connection using the provided database path.
     *
     * @param databasePath location of the SQLite database file
     */
    public DatabaseManager(String databasePath) {

        this.databasePath = databasePath;

    }

    /**
     * Establishes a connection to the SQLite database.
     *
     * @return active database connection
     */
    public Connection connect() {

        try {

            if (connection == null || connection.isClosed()) {

                String url = "jdbc:sqlite:" + databasePath;

                connection = DriverManager.getConnection(url);

                System.out.println("Database connected successfully!");

            }

            return connection;


        } catch (SQLException e) {

            System.out.println("Database connection failed!");

            e.printStackTrace();

            return null;

        }

    }
    /**
     * Closes the database connection.
     */

    public void closeConnection() {

        try {

            if (connection != null) {

                connection.close();

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

    }

}