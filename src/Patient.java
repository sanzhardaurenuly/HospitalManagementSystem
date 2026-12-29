public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;
    public Patient() {
        super();
        diagnosis = "Not assigned";
        outstandingBalance = 0;
    }
    public Patient(String name, int age, String diagnosis, double outstandingBalance) {
        super(name, age);
        if (isValidText(diagnosis)) {
            this.diagnosis = diagnosis;
        } else {
            this.diagnosis = "Not assigned";
        }
        if (Double.isFinite(outstandingBalance) && outstandingBalance >= 0) {
            this.outstandingBalance = outstandingBalance;
        } else {
            this.outstandingBalance = 0;
        }
    }
    private static boolean isValidText(String text) {
        return text != null && !text.isBlank();
    }
    private static boolean isValidAmount(double amount) {
        return Double.isFinite(amount) && amount > 0;
    }
    public String getDiagnosis() {
        return diagnosis;
    }
    public double getOutstandingBalance() {
        return outstandingBalance;
    }
    public boolean setDiagnosis(String diagnosis) {
        if (!isValidText(diagnosis)) {
            return false;
        }
        this.diagnosis = diagnosis;
        return true;
    }
    @Override
    public boolean addCharge(double amount) {
        if (!isValidAmount(amount)) {
            return false;
        }
        double newBalance = outstandingBalance + amount;
        if (!Double.isFinite(newBalance)) {
            return false;
        }
        outstandingBalance = newBalance;
        return true;
    }
    @Override
    public boolean payBill(double amount) {
        if (!isValidAmount(amount) || amount > outstandingBalance) {
            return false;
        }
        outstandingBalance = outstandingBalance - amount;
        return true;
    }
    @Override
    public void displayInfo() {
        System.out.println("Patient #" + id + ": " + getName() + ", age " + getAge()
                + ", diagnosis: " + diagnosis + ", balance: " + outstandingBalance);
    }
    @Override
    public String toString() {
        return super.toString() + ", Diagnosis: " + diagnosis + ", Balance: " + outstandingBalance;
    }
}
