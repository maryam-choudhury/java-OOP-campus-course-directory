
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class FacultyFactory {
    public static ArrayList<Person> createFacultyFromCSV(String filePath) {
        ArrayList<Person> faculty = new ArrayList<>();

        try {
            //List<String> lines = Files.readAllLines(Paths.get(filePath));
            ArrayList<String> lines = new ArrayList<>(Files.readAllLines(Paths.get(filePath)));
            for (String line : lines) {
                String[] values = line.split(",");
                String facultyId = values[0]; // First value is the faculty's ID
                String name = values[1];      // Second value is the faculty's name
                String officeRoom = null;

                // Check for "Room" keyword to identify office room information
                for (String value : values) {
                    if (value.startsWith("ROOM")) {
                        officeRoom = value;
                        break;
                    }
                }

                // Create the faculty object without office parameter
                Person facultyMember = new Faculty(facultyId, name);
                for (int i = 2; i < values.length; i++) {
                    if (!values[i].startsWith("ROOM")) {
                        String courseName = values[i];
                        facultyMember.addCourse(new Course(courseName));
                    }
                }

                // Apply office decorator if an office room is available
                if (officeRoom != null) {
                    facultyMember = new OfficeDecoration(facultyMember, officeRoom);
                }

                faculty.add(facultyMember);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return faculty;
    }
}
