import java.util.Locale;

public class Doctor extends Person {
    private static final String DEFAULT_SPECIALIZATION = "Not assigned";

    private String specialization;
    private double salary;

    public Doctor() {
        super();
        this.specialization = DEFAULT_SPECIALIZATION;
        this.salary = 0;
    }

    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        this.specialization = isValidSpecialization(specialization)
                ? specialization : DEFAULT_SPECIALIZATION;
        this.salary = isValidSalary(salary) ? salary : 0;
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getSalary() {
        return salary;
    }

    public boolean setSpecialization(String specialization) {
        if (!isValidSpecialization(specialization)) {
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

    /** Uses the protected field id inherited from Person directly. */
    public String getDoctorCode() {
        return "D-" + id;
    }

    @Override
    public void displayInfo() {
        System.out.println("Doctor " + getDoctorCode());
        super.displayInfo();
        System.out.println("  Specialization: " + specialization
                + " | Salary: " + String.format(Locale.US, "%.2f", salary));
    }

    @Override
    public String toString() {
        return "Doctor{" + super.toString() + ", specialization='" + specialization
                + "', salary=" + salary + "}";
    }

    private static boolean isValidSpecialization(String specialization) {
        return specialization != null && !specialization.isBlank();
    }

    private static boolean isValidSalary(double salary) {
        return Double.isFinite(salary) && salary >= 0;
    }
}
