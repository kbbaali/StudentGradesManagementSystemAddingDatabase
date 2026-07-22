import javax.swing.*;
import java.awt.*;


/**
 * Provides the graphical user interface for the Student Grades
 * Management System.
 *
 * The GUI allows users to add, update, delete, search, and view
 * student records stored in a SQLite database.
 */
public class StudentGUI extends JFrame {


    private StudentManager manager;

    private JTable table;
    private StudentTableModel tableModel;


    private JTextField idField;
    private JTextField nameField;

    private JComboBox<String> courseBox;

    private JTextField assignmentField;
    private JTextField examField;
    private JTextField attendanceField;


    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton searchButton;
    private JButton clearButton;

    private JButton exitButton;

    /**
     * Creates the main application window.
     *
     * The constructor loads the database selected by the user,
     * initializes GUI components, and registers event listeners.
     */


    public StudentGUI() {

        loadDatabase();

        if (manager == null) {
            System.exit(0);
        }

        setTitle("Student Grades Management System");
        setSize(1100,650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initializeComponents();
        buildGUI();
        registerEvents();
    }
    /**
     * Opens a file chooser allowing the user to select a SQLite database.
     *
     * The selected database path is passed to StudentManager.
     */
    private void loadDatabase() {

        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Select Student Database");

        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {

            String path = chooser.getSelectedFile().getAbsolutePath();

            manager = new StudentManager(path);

        } else {

            JOptionPane.showMessageDialog(this,
                    "No database selected.");

        }
    }
    /**
     * Creates and configures all Swing components used by the GUI.
     */
    private void initializeComponents() {


        idField = new JTextField(15);

        nameField = new JTextField(20);


        courseBox = new JComboBox<>(new String[]{

                "Java Programming",
                "Python Programming",
                "Database Systems",
                "Cloud Computing",
                "Machine Learning",
                "Software Engineering"

        });


        assignmentField = new JTextField(10);

        examField = new JTextField(10);

        attendanceField = new JTextField(10);


        addButton = new JButton("Add");

        updateButton = new JButton("Update");

        deleteButton = new JButton("Delete");

        searchButton = new JButton("Search");

        clearButton = new JButton("Clear");



        exitButton = new JButton("Exit");

        tableModel =
                new StudentTableModel(manager);


        table = new JTable(tableModel);


        table.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );


        table.setRowHeight(25);

    }
    /**
     * Builds the layout of the application window.
     *
     * Adds panels, buttons, text fields, and the student table.
     */

    private void buildGUI() {


        JPanel formPanel =
                new JPanel(new GridBagLayout());


        GridBagConstraints gbc =
                new GridBagConstraints();


        gbc.insets =
                new Insets(5, 5, 5, 5);


        gbc.anchor =
                GridBagConstraints.WEST;


        addFormRow(formPanel, gbc,
                "Student ID:",
                idField, 0);


        addFormRow(formPanel, gbc,
                "Student Name:",
                nameField, 1);


        addFormRow(formPanel, gbc,
                "Course:",
                courseBox, 2);


        addFormRow(formPanel, gbc,
                "Assignment Grade:",
                assignmentField, 3);


        addFormRow(formPanel, gbc,
                "Exam Grade:",
                examField, 4);


        addFormRow(formPanel, gbc,
                "Attendance:",
                attendanceField, 5);


        JPanel buttonPanel =
                new JPanel(new FlowLayout());


        buttonPanel.add(addButton);

        buttonPanel.add(updateButton);

        buttonPanel.add(deleteButton);

        buttonPanel.add(searchButton);

        buttonPanel.add(clearButton);



        buttonPanel.add(exitButton);


        add(formPanel, BorderLayout.NORTH);

        add(new JScrollPane(table),
                BorderLayout.CENTER);

        add(buttonPanel,
                BorderLayout.SOUTH);

    }


    private void addFormRow(
            JPanel panel,
            GridBagConstraints gbc,
            String label,
            Component component,
            int row) {


        gbc.gridx = 0;
        gbc.gridy = row;

        panel.add(new JLabel(label), gbc);


        gbc.gridx = 1;

        panel.add(component, gbc);

    }
    /**
     * Connects button actions and table selection events to their handlers.
     */

    private void registerEvents() {


            addButton.addActionListener(e -> addStudent());

            updateButton.addActionListener(e -> updateStudent());

            deleteButton.addActionListener(e -> deleteStudent());

            searchButton.addActionListener(e -> searchStudent());

            clearButton.addActionListener(e -> clearFields());



            exitButton.addActionListener(e -> System.exit(0));


            table.getSelectionModel()
                    .addListSelectionListener(e -> {


                        if (e.getValueIsAdjusting())
                            return;


                        int row = table.getSelectedRow();


                        if (row < 0)
                            return;


                        Student student =
                                tableModel.getStudent(row);


                        idField.setText(
                                String.valueOf(student.getId())
                        );


                        nameField.setText(
                                student.getName()
                        );


                        courseBox.setSelectedItem(
                                student.getCourse()
                        );


                        assignmentField.setText(
                                String.valueOf(
                                        student.getAssignmentGrade()
                                )
                        );


                        examField.setText(
                                String.valueOf(
                                        student.getExamGrade()
                                )
                        );


                        attendanceField.setText(
                                String.valueOf(
                                        student.getAttendance()
                                )
                        );


                    });


        }

    /**
     * Validates user input and adds a new student record.
     */
        private void addStudent () {


            if (!validateInput())
                return;


            try {


                int id =
                        Integer.parseInt(
                                idField.getText().trim()
                        );


                if (manager.findStudent(id) != null) {


                    JOptionPane.showMessageDialog(
                            this,
                            "Student ID already exists."
                    );


                    idField.requestFocus();

                    return;

                }


                Student student =
                        new Student(

                                id,

                                nameField.getText().trim(),

                                courseBox.getSelectedItem()
                                        .toString(),

                                Double.parseDouble(
                                        assignmentField.getText()
                                ),

                                Double.parseDouble(
                                        examField.getText()
                                ),

                                Double.parseDouble(
                                        attendanceField.getText()
                                )

                        );


                manager.addStudent(student);


                refreshTable();


                clearFields();


                JOptionPane.showMessageDialog(
                        this,
                        "Student added successfully."
                );


            } catch (Exception ex) {


                JOptionPane.showMessageDialog(
                        this,
                        "Invalid student information."
                );


            }


        }
    /**
     * Updates an existing student record using the information entered
     * in the GUI fields.
     */

        private void updateStudent () {


            int id;


            try {


                id =
                        Integer.parseInt(
                                idField.getText().trim()
                        );


            } catch (Exception ex) {


                JOptionPane.showMessageDialog(
                        this,
                        "Enter valid Student ID."
                );


                return;

            }


            Student student =
                    manager.findStudent(id);


            if (student == null) {


                JOptionPane.showMessageDialog(
                        this,
                        "Student not found."
                );


                return;

            }


            int answer =
                    JOptionPane.showConfirmDialog(

                            this,

                            "Update this student?",

                            "Confirm Update",

                            JOptionPane.YES_NO_OPTION
                    );


            if (answer != JOptionPane.YES_OPTION)
                return;


            try {


                boolean updated =
                        manager.updateStudent(

                                id,

                                nameField.getText().trim(),

                                courseBox.getSelectedItem()
                                        .toString(),

                                Double.parseDouble(
                                        assignmentField.getText()
                                ),

                                Double.parseDouble(
                                        examField.getText()
                                ),

                                Double.parseDouble(
                                        attendanceField.getText()
                                )

                        );


                if (updated) {


                    refreshTable();


                    JOptionPane.showMessageDialog(
                            this,
                            "Student updated successfully."
                    );


                } else {


                    JOptionPane.showMessageDialog(
                            this,
                            "Update failed."
                    );


                }


            } catch (Exception ex) {


                JOptionPane.showMessageDialog(
                        this,
                        "Invalid update information."
                );


            }


        }
    /**
     * Deletes a selected student record after user confirmation.
     */

        private void deleteStudent () {


            try {


                int id =
                        Integer.parseInt(
                                idField.getText()
                        );


                int answer =
                        JOptionPane.showConfirmDialog(

                                this,

                                "Delete this student?",

                                "Confirm Delete",

                                JOptionPane.YES_NO_OPTION
                        );


                if (answer != JOptionPane.YES_OPTION)
                    return;


                if (manager.deleteStudent(id)) {


                    refreshTable();


                    clearFields();


                    JOptionPane.showMessageDialog(
                            this,
                            "Student deleted."
                    );


                } else {


                    JOptionPane.showMessageDialog(
                            this,
                            "Student not found."
                    );


                }


            } catch (Exception ex) {


                JOptionPane.showMessageDialog(
                        this,
                        "Select a valid student."
                );


            }


        }
    /**
     * Searches for a student using the entered student ID.
     */

        private void searchStudent () {


            try {


                int id =
                        Integer.parseInt(
                                idField.getText()
                        );


                Student student =
                        manager.findStudent(id);


                if (student == null) {


                    JOptionPane.showMessageDialog(
                            this,
                            "Student not found."
                    );


                    return;

                }


                nameField.setText(
                        student.getName()
                );


                courseBox.setSelectedItem(
                        student.getCourse()
                );


                assignmentField.setText(
                        String.valueOf(
                                student.getAssignmentGrade()
                        )
                );


                examField.setText(
                        String.valueOf(
                                student.getExamGrade()
                        )
                );


                attendanceField.setText(
                        String.valueOf(
                                student.getAttendance()
                        )
                );


            } catch (Exception ex) {


                JOptionPane.showMessageDialog(
                        this,
                        "Enter a valid ID."
                );





        }


            }
    /**
     * Clears all input fields and removes the current table selection.
     */


        private void clearFields () {


            idField.setText("");

            nameField.setText("");

            assignmentField.setText("");

            examField.setText("");

            attendanceField.setText("");


            courseBox.setSelectedIndex(0);


            table.clearSelection();


            idField.requestFocus();


        }

    /**
     * Validates student input values before adding or updating records.
     *
     * @return true if all values are valid, otherwise false
     */
        private boolean validScore ( double score) {


            return score >= 0 && score <= 100;



        }

        private boolean validateInput () {


            try {


                Integer.parseInt(
                        idField.getText().trim()
                );


                if (nameField.getText()
                        .trim()
                        .isEmpty()) {


                    JOptionPane.showMessageDialog(
                            this,
                            "Student name is required."
                    );


                    return false;


                }


                double assignment =
                        Double.parseDouble(
                                assignmentField.getText()
                        );


                double exam =
                        Double.parseDouble(
                                examField.getText()
                        );


                double attendance =
                        Double.parseDouble(
                                attendanceField.getText()
                        );


                if (!validScore(assignment)
                        ||
                        !validScore(exam)
                        ||
                        !validScore(attendance)) {


                    JOptionPane.showMessageDialog(
                            this,
                            "Grades must be between 0 and 100."
                    );


                    return false;


                }


                return true;


            } catch (Exception ex) {


                JOptionPane.showMessageDialog(
                        this,
                        "Invalid input values."
                );


                return false;


            }


        }

    /**
     * Updates the JTable with the latest student information.
     */
        private void refreshTable () {


            tableModel.refresh();


        }


    }
