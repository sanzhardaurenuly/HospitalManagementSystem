import java.util.Locale;
import java.util.Scanner;
public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        scanner.useLocale(Locale.US);
        Patient[] patients = new Patient[3];
        patients[0] = new Patient("Arman Bekov", 34, "Hypertension", 5000);
        patients[1] = new Patient("Dana Serikova", 27, "Migraine", 12000);
        patients[2] = new Patient();
        patients[2].setName("Timur Akhmetov");
        patients[2].setAge(45);
        patients[2].setDiagnosis("Bronchitis");
        Doctor[] doctors = new Doctor[3];
        doctors[0] = new Doctor("Aigerim Sadykova", 41, "Cardiology", 650000);
        doctors[1] = new Doctor("Daniyar Omarov", 38, "Neurology", 600000);
        doctors[2] = new Doctor();
        doctors[2].setName("Madina Kassymova");
        doctors[2].setAge(50);
        doctors[2].setSpecialization("Therapy");
        doctors[2].setSalary(520000);
        Department[] departments = new Department[2];
        departments[0] = new Department("Heart Center", new Doctor[]{doctors[0], doctors[2]});
        departments[1] = new Department("Neurology Center", new Doctor[]{doctors[1], doctors[2]});
        Appointment[] appointments = new Appointment[3];
        appointments[0] = new Appointment(patients[0], doctors[0], "2027-01-12", "09:30", "101");
        appointments[1] = new Appointment(patients[1], doctors[1], "2027-01-12", "11:00", "204");
        appointments[2] = new Appointment(patients[2], doctors[2], "2027-01-13", "14:15", "305");
        Person[] people = new Person[patients.length + doctors.length];
        for (int i = 0; i < patients.length; i++) {
            people[i] = patients[i];
        }
        for (int i = 0; i < doctors.length; i++) {
            people[patients.length + i] = doctors[i];
        }
        showDemo(people, doctors[2], appointments[2]);
        runMenu(people, patients, doctors, departments, appointments);
    }
    private static void showDemo(Person[] people, Doctor doctor, Appointment appointment) {
        System.out.println("===== DEMO: OVERRIDING THROUGH PERSON REFERENCE =====");
        for (int i = 0; i < people.length; i++) {
            people[i].displayInfo();
        }
        System.out.println("===== DEMO: OVERRIDDEN toString() =====");
        System.out.println(people[0]);
        System.out.println("===== DEMO: APPOINTMENT SEES DOCTOR CHANGES =====");
        System.out.println("Before:");
        appointment.displayInfo();
        doctor.setSpecialization("Family Medicine");
        System.out.println("After:");
        appointment.displayInfo();
    }
    private static void runMenu(Person[] people, Patient[] patients, Doctor[] doctors,
                                Department[] departments, Appointment[] appointments) {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");
            switch (choice) {
                case 1:
                    for (int i = 0; i < patients.length; i++) {
                        patients[i].displayInfo();
                    }
                    break;
                case 2:
                    for (int i = 0; i < doctors.length; i++) {
                        doctors[i].displayInfo();
                    }
                    break;
                case 3:
                    for (int i = 0; i < departments.length; i++) {
                        departments[i].displayInfo();
                    }
                    break;
                case 4:
                    for (int i = 0; i < appointments.length; i++) {
                        appointments[i].displayInfo();
                    }
                    break;
                case 5:
                    findPersonById(people);
                    break;
                case 6:
                    addCharge(patients);
                    break;
                case 7:
                    payBill(patients);
                    break;
                case 8:
                    updateSpecialization(doctors);
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Error: there is no such option.");
            }
        }
    }
    private static void printMenu() {
        System.out.println();
        System.out.println("===== HOSPITAL MANAGEMENT SYSTEM =====");
        System.out.println("1 - Display all patients");
        System.out.println("2 - Display all doctors");
        System.out.println("3 - Display departments and their doctors");
        System.out.println("4 - Display appointments and their details");
        System.out.println("5 - Find a person by ID");
        System.out.println("6 - Add a patient charge");
        System.out.println("7 - Pay a patient bill");
        System.out.println("8 - Update a doctor's specialization");
        System.out.println("0 - Exit");
    }
    private static void findPersonById(Person[] people) {
        int id = readInt("Enter person ID: ");
        for (int i = 0; i < people.length; i++) {
            if (people[i].hasId(id)) {
                people[i].displayInfo();
                return;
            }
        }
        System.out.println("Error: person with ID " + id + " not found.");
    }
    private static void addCharge(Patient[] patients) {
        Patient patient = findPatient(patients);
        if (patient == null) {
            return;
        }
        double amount = readDouble("Enter charge amount: ");
        if (patient.addCharge(amount)) {
            System.out.println("Success: charge added. Balance: " + patient.getOutstandingBalance());
        } else {
            System.out.println("Error: charge rejected. Balance: " + patient.getOutstandingBalance());
        }
    }
    private static void payBill(Patient[] patients) {
        Patient patient = findPatient(patients);
        if (patient == null) {
            return;
        }
        double amount = readDouble("Enter payment amount: ");
        if (patient.payBill(amount)) {
            System.out.println("Success: payment accepted. Balance: " + patient.getOutstandingBalance());
        } else {
            System.out.println("Error: payment rejected. Balance: " + patient.getOutstandingBalance());
        }
    }
    private static void updateSpecialization(Doctor[] doctors) {
        Doctor doctor = findDoctor(doctors);
        if (doctor == null) {
            return;
        }
        System.out.print("Enter new specialization: ");
        String specialization = scanner.nextLine();
        if (doctor.setSpecialization(specialization)) {
            System.out.println("Success: specialization is now " + doctor.getSpecialization());
        } else {
            System.out.println("Error: specialization must not be blank. It is still " + doctor.getSpecialization());
        }
    }
    private static Patient findPatient(Patient[] patients) {
        int id = readInt("Enter patient ID: ");
        for (int i = 0; i < patients.length; i++) {
            if (patients[i].hasId(id)) {
                return patients[i];
            }
        }
        System.out.println("Error: patient with ID " + id + " not found.");
        return null;
    }
    private static Doctor findDoctor(Doctor[] doctors) {
        int id = readInt("Enter doctor ID: ");
        for (int i = 0; i < doctors.length; i++) {
            if (doctors[i].hasId(id)) {
                return doctors[i];
            }
        }
        System.out.println("Error: doctor with ID " + id + " not found.");
        return null;
    }
    private static int readInt(String message) {
        System.out.print(message);
        while (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.println("Error: enter a whole number.");
            System.out.print(message);
        }
        int number = scanner.nextInt();
        scanner.nextLine();
        return number;
    }
    private static double readDouble(String message) {
        System.out.print(message);
        while (!scanner.hasNextDouble()) {
            scanner.nextLine();
            System.out.println("Error: enter a number.");
            System.out.print(message);
        }
        double number = scanner.nextDouble();
        scanner.nextLine();
        return number;
    }
}
