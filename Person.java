/** Direct superclass of Patient and Doctor. Its own superclass is Object. */
public class Person {
    private static final String DEFAULT_NAME = "Unknown";
    private static final int DEFAULT_AGE = 0;
    private static final int MAX_AGE = 120;

    // One counter shared by all people, so IDs are unique across both subclasses.
    private static int idGenerator = 1;

    protected int id;
    private String name;
    private int age;

    public Person() {
        this(DEFAULT_NAME, DEFAULT_AGE);
    }

    public Person(String name, int age) {
        this.id = idGenerator++;
        this.name = isValidName(name) ? name : DEFAULT_NAME;
        this.age = isValidAge(age) ? age : DEFAULT_AGE;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    /** Returns false and keeps the old name if the new one is null or blank. */
    public boolean setName(String name) {
        if (!isValidName(name)) {
            return false;
        }
        this.name = name;
        return true;
    }

    /** Returns false and keeps the old age if the new one is outside 0-120. */
    public boolean setAge(int age) {
        if (!isValidAge(age)) {
            return false;
        }
        this.age = age;
        return true;
    }

    /** Package-private helper: Main uses it when searching people by ID. */
    boolean hasId(int searchedId) {
        return id == searchedId;
    }

    public void displayInfo() {
        System.out.println("  ID: " + id + " | Name: " + name + " | Age: " + age);
    }

    @Override
    public String toString() {
        return "id=" + id + ", name='" + name + "', age=" + age;
    }

    private static boolean isValidName(String name) {
        return name != null && !name.isBlank();
    }

    private static boolean isValidAge(int age) {
        return age >= 0 && age <= MAX_AGE;
    }
}
