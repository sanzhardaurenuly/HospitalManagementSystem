public class Doctor extends Person {
    private String specialization;
    private double salary;
    public Doctor() {
        super();
        specialization = "Not assigned";
        salary = 0;
    }
    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        if (isValidText(specialization)) {
            this.specialization = specialization;
        } else {
            this.specialization = "Not assigned";
        }
        if (isValidSalary(salary)) {
            this.salary = salary;
        } else {
            this.salary = 0;
        }
    }
    private static boolean isValidText(String text) {
        return text != null && !text.isBlank();
    }
    private static boolean isValidSalary(double salary) {
        return Double.isFinite(salary) && salary >= 0;
    }
    public String getSpecialization() {
        return specialization;
    }
    public double getSalary() {
        return salary;
    }
    public boolean setSpecialization(String specialization) {
        if (!isValidText(specialization)) {
            return false;
        }
        this.specialization = specialization;
        return true;
    }
    public boolean setSalary(double salary) {
        if (!isValidSalary(salary)) {
            return false;
        }
        this.salary = salary;
        return true;
    }
    @Override
    public void displayInfo() {
        System.out.println("Doctor #" + id + ": " + getName() + ", age " + getAge()
                + ", specialization: " + specialization + ", salary: " + salary);
    }
    @Override
    public String toString() {
        return super.toString() + ", Specialization: " + specialization + ", Salary: " + salary;
    }
}
