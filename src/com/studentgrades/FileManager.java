import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class FileManager {


    // Save students to a text file
    public static void save(ArrayList<Student> students, File file)
            throws Exception {


        PrintWriter writer =
                new PrintWriter(file);



        for(Student s : students){


            writer.println(
                    s.getId() + "," +
                            s.getName() + "," +
                            s.getCourse() + "," +
                            s.getAssignmentGrade() + "," +
                            s.getExamGrade() + "," +
                            s.getAttendance()
            );


        }



        writer.close();

    }







    // Load students from a text file
    public static ArrayList<Student> load(File file)
            throws Exception {



        ArrayList<Student> students =
                new ArrayList<>();



        Scanner scanner =
                new Scanner(file);





        while(scanner.hasNextLine()){



            String line =
                    scanner.nextLine();



            String[] data =
                    line.split(",");





            if(data.length == 6){



                Student student =
                        new Student(

                                Integer.parseInt(data[0]),

                                data[1],

                                data[2],

                                Double.parseDouble(data[3]),

                                Double.parseDouble(data[4]),

                                Double.parseDouble(data[5])

                        );



                students.add(student);


            }


        }





        scanner.close();



        return students;

    }


}