public class Course {
    private String courseName;  // Nov 12th - replacing courseNum w/ courseName

    public Course(String courseName) {
        this.courseName = courseName;  
    }

    public String getCourseName() {
        return courseName;
    }

    @Override
    public String toString() {
        return courseName;  // Display course name
    }
}


