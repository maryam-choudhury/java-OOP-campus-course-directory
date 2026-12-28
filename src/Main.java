
// import java.util.ArrayList;
// import java.util.List;
// import java.util.regex.Pattern;

// public class Main {
//     public static void main(String[] args) {
//         ArrayList<Person> students = StudentFactory.createStudentsFromCSV("StudentData.csv");
//         ArrayList<Person> facultyList = FacultyFactory.createFacultyFromCSV("FacultyData.csv");

//         System.out.println("Students and their courses:");
//         for (Person student : students) {
//             System.out.println(student);  // Rely on toString() for location output
//         }
        
        
//         System.out.println("\nFaculty and their courses:");
//         for (Person faculty : facultyList) {
//             System.out.println(faculty);  // Rely on toString() for location output
//         }

//         // Requirement: Use a regular expression to find faculty teaching "CS" courses
//         System.out.println("\nFaculty teaching CS courses:");
//         Pattern csPattern = Pattern.compile("^CS");  // Regular expression for course names starting with "CS"
//         for (Person faculty : facultyList) {
//             for (Course course : faculty.getCourses()) {
//                 if (csPattern.matcher(course.getCourseName()).find()) {  // Match "CS" prefix with regex
//                     System.out.println(faculty.getName() + " teaches " + course);  // Print faculty teaching CS course
//                 }
//             }
//         }

//         // Requirement: Print out all students that a faculty has in a given course
//         System.out.println("\nStudents enrolled in each faculty member's courses:");
//         for (Person faculty : facultyList) {
//             System.out.println("Faculty: " + faculty.getName());
//             for (Course facultyCourse : faculty.getCourses()) {
//                 System.out.println("  Course: " + facultyCourse.getCourseName());

//                 boolean studentsEnrolled = false;  // Flag to check if there are any students enrolled
//                 for (Person student : students) {
//                     for (Course studentCourse : student.getCourses()) {
//                         if (studentCourse.getCourseName().equals(facultyCourse.getCourseName())) {
//                             System.out.println("    Enrolled Student: " + student.getName());
//                             studentsEnrolled = true;
//                             break;  // Stop searching after finding a match
//                         }
//                     }
//                 }

//                 // If no students are found for the course, indicate no enrollment
//                 if (!studentsEnrolled) {
//                     System.out.println("    No students enrolled in this course.");
//                 }
//             }
//         }
//     }   
// }


// /*Need to figure out how to get list of people enrolled in a given faculties course and list of faculty members teaching CS Courses */

//import java.nio.file.Files;
//import java.nio.file.Paths;
import java.util.ArrayList;
//import java.util.List;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        ArrayList<Person> students = StudentFactory.createStudentsFromCSV("StudentData.csv");
        ArrayList<Person> facultyList = FacultyFactory.createFacultyFromCSV("FacultyData.csv");

        System.out.println("Students and their courses:");
        for (Person student : students) {
            System.out.println(student);  // Rely on toString() for location output
        }
        
        System.out.println("\nFaculty and their courses:");
        for (Person faculty : facultyList) {
            System.out.println(faculty);  // Rely on toString() for location output
        }

        // Requirement: Use a regular expression to find faculty teaching "CS" courses
        System.out.println("\nFaculty teaching CS courses:");
        Pattern csPattern = Pattern.compile("^CS");  // Regular expression for course names starting with "CS"
        for (Person faculty : facultyList) {
            boolean teachesCS = false;
            for (Course course : faculty.getCourses()) {
                if (csPattern.matcher(course.getCourseName()).find()) {  // Match "CS" prefix with regex
                    teachesCS = true;
                    break;
                }
            }
            if (teachesCS) {
                System.out.println(faculty);  // Print entire faculty object if they teach CS courses
            }
        }

        // Requirement: Print out all students that a faculty has in a given course
        System.out.println("\nStudents enrolled in each faculty member's courses:");
        for (Person faculty : facultyList) {
            System.out.println("Faculty: " + faculty.getName());
            for (Course facultyCourse : faculty.getCourses()) {
                System.out.println("  Course: " + facultyCourse.getCourseName());

                boolean studentsEnrolled = false;  // Flag to check if there are any students enrolled
                for (Person student : students) {
                    for (Course studentCourse : student.getCourses()) {
                        if (studentCourse.getCourseName().equals(facultyCourse.getCourseName())) {
                            System.out.println("    Enrolled Student: " + student.getName());
                            studentsEnrolled = true;
                            break;  // Stop searching after finding a match
                        }
                    }
                }

                // If no students are found for the course, indicate no enrollment
                if (!studentsEnrolled) {
                    System.out.println("    No students enrolled in this course.");
                }
            }
        }
    }
}
