import java.util.Locale;

public class Patient extends Person implements Billable {
    private static final String DEFAULT_DIAGNOSIS = "Not assigned";

    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        this.diagnosis = DEFAULT_DIAGNOSIS;
        this.outstandingBalance = 0;
    }

    public Patient(String name, int age, String diagnosis, double outstandingBalance) {
        super(name, age);
        this.diagnosis = isValidDiagnosis(diagnosis) ? diagnosis : DEFAULT_DIAGNOSIS;
        this.outstandingBalance = isValidBalance(outstandingBalance) ? outstandingBalance : 0;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public boolean setDiagnosis(String diagnosis) {
        if (!isValidDiagnosis(diagnosis)) {
            return false;
        }
        this.diagnosis = diagnosis;
        return true;
    }

    // There is no balance setter: the balance changes only through addCharge and payBill.
    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    @Override
    public boolean addCharge(double amount) {
        if (!isPositiveAmount(amount)) {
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
        if (!isPositiveAmount(amount) || amount > outstandingBalance) {
            return false;
        }
        outstandingBalance -= amount;
        return true;
    }

    /** Uses the protected field id inherited from Person directly. */
    public String getPatientCode() {
        return "P-" + id;
    }

    @Override
    public void displayInfo() {
        System.out.println("Patient " + getPatientCode());
        super.displayInfo();
        System.out.println("  Diagnosis: " + diagnosis
                + " | Balance: " + String.format(Locale.US, "%.2f", outstandingBalance));
    }

    @Override
    public String toString() {
        return "Patient{" + super.toString() + ", diagnosis='" + diagnosis
                + "', outstandingBalance=" + outstandingBalance + "}";
    }

    private static boolean isValidDiagnosis(String diagnosis) {
        return diagnosis != null && !diagnosis.isBlank();
    }

    private static boolean isValidBalance(double balance) {
        return Double.isFinite(balance) && balance >= 0;
    }

    private static boolean isPositiveAmount(double amount) {
        return Double.isFinite(amount) && amount > 0;
    }
}
