
public class OfficeDecoration extends LocationDecoration {
    private String officeRoom;

    public OfficeDecoration(Person person, String officeRoom) {
        super(person);
        this.officeRoom = officeRoom;
    }

    @Override
    public String getLocation() {
        return "Office " + officeRoom;
    }

    @Override
    public String toString() {
        return person.toString().replace("Location: " + person.getLocation(), "") + ", Location: " + getLocation();
    }

    @Override
    public void addCourse(Course course) {
        person.addCourse(course);
    }
}
