package hospital;

/** Common part of every patient and doctor. */
public class Person {
    private static int idGenerator = 1;

    protected int id;
    private String name = "Unknown";
    private int age = 0;

    public Person() {
        id = idGenerator++;
    }

    public Person(String name, int age) {
        this(); // generates the ID and leaves the safe defaults
        if (isNameValid(name)) {
            this.name = name;
        }
        if (isAgeValid(age)) {
            this.age = age;
        }
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public boolean setName(String name) {
        if (isNameValid(name)) {
            this.name = name;
            return true;
        }
        return false;
    }

    public int getAge() {
        return age;
    }

    public boolean setAge(int age) {
        if (isAgeValid(age)) {
            this.age = age;
            return true;
        }
        return false;
    }

    public void displayInfo() {
        System.out.println("[" + id + "] " + name + ", age " + age);
    }

    @Override
    public String toString() {
        return "#" + id + " " + name + " (" + age + ")";
    }

    private boolean isNameValid(String value) {
        return value != null && !value.isBlank();
    }

    private boolean isAgeValid(int value) {
        return value >= 0 && value <= 120;
    }
}
