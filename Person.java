public abstract class Person {
    // Encapsulation: Private attributes
    private String id;
    private String name;

    public Person(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    // Polymorphism: Abstract method for child classes to implement
    public abstract void displayRole();
}