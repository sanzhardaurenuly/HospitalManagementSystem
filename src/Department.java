public class Department {
    private String name;
    private Doctor[] doctors;
    public Department(String name, Doctor[] doctors) {
        if (isValidText(name)) {
            this.name = name;
        } else {
            this.name = "Not assigned";
        }
        if (doctors != null) {
            this.doctors = doctors.clone();
        } else {
            this.doctors = new Doctor[0];
        }
    }
    private static boolean isValidText(String text) {
        return text != null && !text.isBlank();
    }
    public String getName() {
        return name;
    }
    public boolean setName(String name) {
        if (!isValidText(name)) {
            return false;
        }
        this.name = name;
        return true;
    }
    public void displayInfo() {
        System.out.println("Department: " + name);
        for (int i = 0; i < doctors.length; i++) {
            if (doctors[i] != null) {
                doctors[i].displayInfo();
            }
        }
    }
    @Override
    public String toString() {
        return "Department: " + name + ", Doctors: " + doctors.length;
    }
}
