/**
 * Association: refers to an existing Patient and an existing Doctor.
 * Composition: creates and owns its AppointmentDetails.
 */
public class Appointment {
    private final Patient patient;
    private final Doctor doctor;
    private final AppointmentDetails details;

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        if (patient == null || doctor == null) {
            throw new IllegalArgumentException("Appointment needs an existing patient and doctor");
        }
        this.patient = patient;
        this.doctor = doctor;
        this.details = new AppointmentDetails(date, time, room);
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    /** The details object stays hidden; it can be changed only through this method. */
    public boolean reschedule(String date, String time, String room) {
        return details.update(date, time, room);
    }

    public void displayInfo() {
        System.out.println("=== Appointment ===");
        System.out.println(details);
        patient.displayInfo();
        doctor.displayInfo();
    }

    @Override
    public String toString() {
        return "Appointment{" + details + ", patient=" + patient.getName()
                + ", doctor=" + doctor.getName()
                + " (" + doctor.getSpecialization() + ")}";
    }
}
