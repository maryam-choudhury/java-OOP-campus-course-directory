// Person.java
import java.util.ArrayList;

public abstract class Person {
    protected String id;
    protected String name;
    protected ArrayList<Course> courses;

    public Person(String id, String name) {
        this.id = id;
        this.name = name;
        this.courses = new ArrayList<>();
    }

    // Abstract method that subclasses must implement
    public abstract void addCourse(Course course);

    public ArrayList<Course> getCourses() {
        return courses;
    }

    public String getName() {
        return name;
    }

    public String getId(){
        return id;
    }

    protected abstract String getLocation();
}


