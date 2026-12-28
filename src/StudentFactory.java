// StudentFactory.java
// UPDATE 11/14/24: Apply DormDecoration for student dorm room

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
//import java.util.List;

public class StudentFactory {
    public static ArrayList<Person> createStudentsFromCSV(String filePath) {
        ArrayList<Person> students = new ArrayList<>();
        
        try {
            ArrayList<String> lines = new ArrayList<>(Files.readAllLines(Paths.get(filePath)));
            for (String line : lines) {
                String[] values = line.split(",");
                String studentId = values[0]; // First value is the student's ID
                String name = values[1];      // Second value is the student's name
                String dormRoom = null;

                // Check for "Dorm" keyword to identify dorm room information
                for (String value : values) {
                    if (value.startsWith("DORM")) {
                        dormRoom = value;
                        break;
                    }
                }

                // Create the student object
                Person student = new Student(studentId, name);
                for (int i = 2; i < values.length; i++) {
                    if (!values[i].startsWith("DORM")) {  // Exclude dorm info from courses
                        String courseName = values[i];
                        student.addCourse(new Course(courseName));
                    }
                }

                // Apply dorm decorator if dorm room is available
                if (dormRoom != null) {
                    student = new DormDecoration(student, dormRoom);
                }

                students.add(student);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return students;
    }
}



