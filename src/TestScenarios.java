public class TestScenarios {
    public static void main(String[] args) {
        System.out.println("--- 1. Unique IDs ---");
        Patient patient = new Patient("Arman Bekov", 34, "Hypertension", 5000);
        Doctor doctor = new Doctor("Aigerim Sadykova", 41, "Cardiology", 650000);
        Patient emptyPatient = new Patient();
        Doctor emptyDoctor = new Doctor();
        System.out.println(patient.getId() + " " + doctor.getId() + " " + emptyPatient.getId() + " " + emptyDoctor.getId());
        System.out.println("--- 2. Invalid constructor input ---");
        System.out.println(new Doctor("   ", 150, "", -100));
        System.out.println(new Patient(null, -1, null, Double.NaN));
        System.out.println("--- 3. Invalid setters ---");
        System.out.println(doctor.setName("") + " " + doctor.setAge(121) + " " + doctor.setSalary(Double.POSITIVE_INFINITY));
        System.out.println(doctor);
        System.out.println("--- 4. Charge 2000 to balance 5000 ---");
        System.out.println(patient.addCharge(2000) + " " + patient.getOutstandingBalance());
        System.out.println("--- 5. Pay 3000 from balance 7000 ---");
        System.out.println(patient.payBill(3000) + " " + patient.getOutstandingBalance());
        System.out.println("--- 6. Pay 5000 from balance 4000 ---");
        System.out.println(patient.payBill(5000) + " " + patient.getOutstandingBalance());
        System.out.println("--- 7. Zero, negative and nonfinite amounts ---");
        double[] badAmounts = {0, -50, Double.NaN, Double.POSITIVE_INFINITY};
        for (int i = 0; i < badAmounts.length; i++) {
            System.out.println(badAmounts[i] + ": charge " + patient.addCharge(badAmounts[i])
                    + ", pay " + patient.payBill(badAmounts[i]) + ", balance " + patient.getOutstandingBalance());
        }
        Patient richPatient = new Patient("Big Balance", 40, "Test", Double.MAX_VALUE);
        System.out.println("overflow charge: " + richPatient.addCharge(Double.MAX_VALUE)
                + ", balance still finite: " + Double.isFinite(richPatient.getOutstandingBalance()));
        System.out.println("--- 8. Appointment sees the new specialization ---");
        Appointment appointment = new Appointment(patient, doctor, "2027-01-12", "09:30", "101");
        doctor.setSpecialization("Cardiac Surgery");
        appointment.displayInfo();
        System.out.println("--- 9. Department and owned details ---");
        Department department = new Department("Heart Center", new Doctor[]{doctor, emptyDoctor});
        department.displayInfo();
        System.out.println(new Appointment(patient, doctor, "", null, "101"));
    }
}
