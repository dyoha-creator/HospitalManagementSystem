/** Simple test runner without libraries. Run its main method to repeat the checks. */
public class HospitalTest {
    private static int failed = 0;

    public static void main(String[] args) {
        testUniqueIds();
        testInvalidInput();
        testBilling();
        testRelationships();
        System.out.println(failed == 0 ? "ALL TESTS PASSED" : "FAILED: " + failed);
    }

    private static void testUniqueIds() {
        Person[] people = {new Patient(), new Doctor(),
                new Patient("A", 1, "Flu", 0), new Doctor("B", 30, "Surgery", 1)};
        boolean unique = true;
        for (int i = 0; i < people.length; i++) {
            for (int j = i + 1; j < people.length; j++) {
                unique = unique && people[i].getId() != people[j].getId();
            }
        }
        check("IDs are unique across Patient and Doctor", true, unique);
    }

    private static void testInvalidInput() {
        Patient badPatient = new Patient("  ", 121, null, -1);
        check("Blank name in constructor", "Unknown", badPatient.getName());
        check("Age 121 in constructor", 0, badPatient.getAge());
        check("Null diagnosis in constructor", "Not assigned", badPatient.getDiagnosis());
        check("Negative balance in constructor", 0.0, badPatient.getOutstandingBalance());

        Doctor badDoctor = new Doctor(null, -1, "", Double.NaN);
        check("Null name in constructor", "Unknown", badDoctor.getName());
        check("Blank specialization in constructor", "Not assigned", badDoctor.getSpecialization());
        check("NaN salary in constructor", 0.0, badDoctor.getSalary());

        Doctor doctor = new Doctor("Elena", 39, "Neurology", 1000);
        check("setName(blank) rejected", false, doctor.setName(" "));
        check("Name unchanged", "Elena", doctor.getName());
        check("setAge(-5) rejected", false, doctor.setAge(-5));
        check("Age unchanged", 39, doctor.getAge());
        check("setAge(120) accepted", true, doctor.setAge(120));
        check("setSalary(-1) rejected", false, doctor.setSalary(-1));
        check("setSalary(Infinity) rejected", false, doctor.setSalary(Double.POSITIVE_INFINITY));
        check("Salary unchanged", 1000.0, doctor.getSalary());
    }

    private static void testBilling() {
        Patient patient = new Patient("Aruzhan", 34, "Arrhythmia", 5000);
        check("Charge 2000 accepted", true, patient.addCharge(2000));
        check("Balance 5000 + 2000", 7000.0, patient.getOutstandingBalance());
        check("Pay 3000 accepted", true, patient.payBill(3000));
        check("Balance 7000 - 3000", 4000.0, patient.getOutstandingBalance());
        check("Pay 5000 from 4000 rejected", false, patient.payBill(5000));

        double[] invalidAmounts = {0, -100, Double.NaN, Double.POSITIVE_INFINITY};
        for (double amount : invalidAmounts) {
            check("addCharge(" + amount + ") rejected", false, patient.addCharge(amount));
            check("payBill(" + amount + ") rejected", false, patient.payBill(amount));
        }
        check("Balance unchanged after rejections", 4000.0, patient.getOutstandingBalance());

        Patient rich = new Patient("Max", 40, "Flu", Double.MAX_VALUE);
        check("Charge that overflows to Infinity rejected", false, rich.addCharge(Double.MAX_VALUE));
        check("Balance unchanged after overflow", Double.MAX_VALUE, rich.getOutstandingBalance());
    }

    private static void testRelationships() {
        Patient patient = new Patient("Timur", 52, "Migraine", 0);
        Doctor doctor = new Doctor("Elena", 39, "Neurology", 1000);
        Department department = new Department("Brain Center", new Doctor[]{doctor});
        Appointment appointment = new Appointment(patient, doctor, "2027-01-11", "11:00", "310");

        check("Department keeps the same doctor", true, department.getDoctors()[0] == doctor);
        check("Appointment keeps the same patient", true, appointment.getPatient() == patient);
        doctor.setSpecialization("Neurosurgery");
        check("Appointment shows new specialization", true,
                appointment.toString().contains("Neurosurgery"));
        check("Appointment shows its own details", true,
                appointment.toString().contains("Date: 2027-01-11 | Time: 11:00 | Room: 310"));
        check("Reschedule with blank room rejected", false,
                appointment.reschedule("2027-02-01", "10:00", " "));
        check("Details unchanged", true, appointment.toString().contains("Date: 2027-01-11"));
    }

    private static void check(String name, Object expected, Object actual) {
        boolean passed = expected.equals(actual);
        if (!passed) {
            failed++;
        }
        System.out.println((passed ? "PASS" : "FAIL") + " | " + name
                + " | expected: " + expected + " | actual: " + actual);
    }
}
