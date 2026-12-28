
public class DormDecoration extends LocationDecoration {
    private String dormLocation;

    public DormDecoration(Person person, String dormLocation) {
        super(person);
        this.dormLocation = dormLocation;
    }

    @Override
    public String getLocation() {
        return "Dorm Room: " + dormLocation;
    }

    @Override
    public String toString() {
        return person.toString().replace("Location: " + person.getLocation(), "") + ", Location: " + getLocation(); // get rid of duplicates
    }

    @Override
    public void addCourse(Course course) {
        person.addCourse(course);
    }
}
