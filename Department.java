/** Aggregation: a department groups doctors that were created outside of it. */
public class Department {
    private static final String DEFAULT_NAME = "Unknown";

    private String name;
    private Doctor[] doctors;

    public Department(String name, Doctor[] doctors) {
        this.name = isValidName(name) ? name : DEFAULT_NAME;
        // The array is copied, but it still refers to the same Doctor objects.
        this.doctors = doctors == null ? new Doctor[0] : doctors.clone();
    }

    public String getName() {
        return name;
    }

    public boolean setName(String name) {
        if (!isValidName(name)) {
            return false;
        }
        this.name = name;
        return true;
    }

    /** Returns a copy so that outside code cannot change the internal array. */
    public Doctor[] getDoctors() {
        return doctors.clone();
    }

    public void displayInfo() {
        System.out.println("=== Department: " + name + " ===");
        if (doctors.length == 0) {
            System.out.println("No doctors in this department.");
        }
        for (Doctor doctor : doctors) {
            if (doctor != null) {
                doctor.displayInfo();
            }
        }
    }

    @Override
    public String toString() {
        return "Department{name='" + name + "', doctors=" + doctors.length + "}";
    }

    private static boolean isValidName(String name) {
        return name != null && !name.isBlank();
    }
}
