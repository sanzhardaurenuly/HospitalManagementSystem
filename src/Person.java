public class Person {
    private static int idGenerator = 1;
    protected int id;
    private String name;
    private int age;
    public Person() {
        id = idGenerator++;
        name = "Unknown";
        age = 0;
    }
    public Person(String name, int age) {
        id = idGenerator++;
        if (isValidName(name)) {
            this.name = name;
        } else {
            this.name = "Unknown";
        }
        if (isValidAge(age)) {
            this.age = age;
        } else {
            this.age = 0;
        }
    }
    private static boolean isValidName(String name) {
        return name != null && !name.isBlank();
    }
    private static boolean isValidAge(int age) {
        return age >= 0 && age <= 120;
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
    public boolean setName(String name) {
        if (!isValidName(name)) {
            return false;
        }
        this.name = name;
        return true;
    }
    public boolean setAge(int age) {
        if (!isValidAge(age)) {
            return false;
        }
        this.age = age;
        return true;
    }
    boolean hasId(int searchId) {
        return id == searchId;
    }
    public void displayInfo() {
        System.out.println("Person #" + id + ": " + name + ", age " + age);
    }
    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Age: " + age;
    }
}
