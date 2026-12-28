
public class Faculty extends Person {
    public Faculty(String id, String name) {
        super(id, name);
    }

    @Override
    public void addCourse(Course course) {
        this.courses.add(course);
    }

    @Override
    public String getLocation() {
        return "Office location not assigned";  // Default for undecorated faculty
    }

    @Override
    public String toString() {
        return "Faculty ID: " + id + ", Name: " + name + ", Courses: " + courses;
    }
}
