
public class Student extends Person {
    public Student(String id, String name) {
        super(id, name);
    }

    @Override
    public void addCourse(Course course) {
        this.courses.add(course);
    }

    @Override
    public String getLocation() {
        return "Dorm location not assigned";  // Default for undecorated student
    }

    @Override
    public String toString() {
        return "Student ID: " + id + ", Name: " + name + ", Courses: " + courses;
    }
}
