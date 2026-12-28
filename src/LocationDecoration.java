
// LocationDecoration.java
// Abstract decorator class for location
public abstract class LocationDecoration extends Person {
    protected Person person;  // The original Person object being decorated

    public LocationDecoration(Person person) {
        super(person.getId(), person.getName());
        this.person = person;
    }

    @Override
    public String getLocation() {
        return person.getLocation();  // Delegate to decorated person
    }

    @Override
    public String toString() {
        return person.toString();  // Avoid extra location calls here
    }
}
