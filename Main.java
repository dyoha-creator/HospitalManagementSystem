import java.util.Locale;
import java.util.Scanner;

public class Main {
    private static final int INVALID_NUMBER = -1;

    public static void main(String[] args) {
        Patient[] patients = createPatients();
        Doctor[] doctors = createDoctors();
        Department[] departments = {
                new Department("Heart and Brain Center", new Doctor[]{doctors[0], doctors[1]}),
                new Department("Children's Department", new Doctor[]{doctors[2]})
        };
        Appointment[] appointments = {
                new Appointment(patients[0], doctors[0], "2027-01-11", "09:30", "204"),
                new Appointment(patients[1], doctors[1], "2027-01-11", "11:00", "310"),
                new Appointment(patients[2], doctors[2], "2027-01-12", "14:15", "105")
        };
        Person[] people = joinPeople(patients, doctors);

        demonstrateOverriding(people);
        demonstrateSharedReference(doctors[1], appointments[1]);

        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US); // decimal point is always "."
        runMenu(scanner, patients, doctors, departments, appointments, people);
        scanner.close();
    }

    // ---------- Creating objects ----------

    private static Patient[] createPatients() {
        Patient first = new Patient("Aruzhan Seitkali", 34, "Arrhythmia", 5000);
        Patient second = new Patient("Timur Akhmetov", 52, "Migraine", 12500);

        // No-argument constructor, then setters.
        Patient third = new Patient();
        third.setName("Alina Kim");
        third.setAge(7);
        third.setDiagnosis("Bronchitis");
        third.addCharge(3200);

        return new Patient[]{first, second, third};
    }

    private static Doctor[] createDoctors() {
        Doctor first = new Doctor("Marat Ospanov", 47, "Cardiology", 650000);
        Doctor second = new Doctor("Elena Petrova", 39, "Neurology", 580000);

        Doctor third = new Doctor();
        third.setName("Dana Iskakova");
        third.setAge(31);
        third.setSpecialization("Pediatrics");
        third.setSalary(470000);

        return new Doctor[]{first, second, third};
    }

    private static Person[] joinPeople(Patient[] patients, Doctor[] doctors) {
        Person[] people = new Person[patients.length + doctors.length];
        int index = 0;
        for (Patient patient : patients) {
            people[index++] = patient;
        }
        for (Doctor doctor : doctors) {
            people[index++] = doctor;
        }
        return people;
    }

    // ---------- Demonstrations ----------

    private static void demonstrateOverriding(Person[] people) {
        System.out.println("--- Demo 1: displayInfo() through a Person reference ---");
        for (Person person : people) {
            person.displayInfo();
        }
        System.out.println("\n--- Demo 2: toString() overridden from Object ---");
        Object object = people[0];
        System.out.println(object);
    }

    private static void demonstrateSharedReference(Doctor doctor, Appointment appointment) {
        System.out.println("\n--- Demo 3: a doctor's change is visible in the appointment ---");
        System.out.println("Before: " + appointment);
        doctor.setSpecialization("Neurosurgery");
        System.out.println("After:  " + appointment);
    }

    // ---------- Menu ----------

    private static void runMenu(Scanner scanner, Patient[] patients, Doctor[] doctors,
                                Department[] departments, Appointment[] appointments,
                                Person[] people) {
        boolean running = true;
        while (running) {
            printMenu();
            if (!scanner.hasNext()) { // input stream was closed
                break;
            }
            int choice = readInt(scanner);
            switch (choice) {
                case 1:
                    displayPeople(patients);
                    break;
                case 2:
                    displayPeople(doctors);
                    break;
                case 3:
                    for (Department department : departments) {
                        department.displayInfo();
                    }
                    break;
                case 4:
                    for (Appointment appointment : appointments) {
                        appointment.displayInfo();
                    }
                    break;
                case 5:
                    showPersonById(scanner, people);
                    break;
                case 6:
                    addCharge(scanner, patients);
                    break;
                case 7:
                    payBill(scanner, patients);
                    break;
                case 8:
                    updateSpecialization(scanner, doctors);
                    break;
                case 0:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Error: choose a number from 0 to 8.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n===== Hospital Management System =====");
        System.out.println("1 - Display all patients");
        System.out.println("2 - Display all doctors");
        System.out.println("3 - Display departments and their doctors");
        System.out.println("4 - Display appointments and their details");
        System.out.println("5 - Find a person by ID");
        System.out.println("6 - Add a patient charge");
        System.out.println("7 - Pay a patient bill");
        System.out.println("8 - Update a doctor's specialization");
        System.out.println("0 - Exit");
        System.out.print("Your choice: ");
    }

    // Patient[] and Doctor[] can both be passed where Person[] is expected.
    private static void displayPeople(Person[] people) {
        for (Person person : people) {
            person.displayInfo();
        }
    }

    private static void showPersonById(Scanner scanner, Person[] people) {
        System.out.print("Person ID: ");
        Person person = findById(people, readInt(scanner));
        if (person == null) {
            System.out.println("Error: person with this ID was not found.");
        } else {
            person.displayInfo();
        }
    }

    private static void addCharge(Scanner scanner, Patient[] patients) {
        System.out.print("Patient ID: ");
        Patient patient = (Patient) findById(patients, readInt(scanner));
        if (patient == null) {
            System.out.println("Error: patient with this ID was not found.");
            return;
        }
        System.out.print("Charge amount: ");
        if (patient.addCharge(readDouble(scanner))) {
            System.out.println("Success: charge added.");
        } else {
            System.out.println("Error: charge rejected. The amount must be a positive number.");
        }
        printBalance(patient);
    }

    private static void payBill(Scanner scanner, Patient[] patients) {
        System.out.print("Patient ID: ");
        Patient patient = (Patient) findById(patients, readInt(scanner));
        if (patient == null) {
            System.out.println("Error: patient with this ID was not found.");
            return;
        }
        System.out.print("Payment amount: ");
        if (patient.payBill(readDouble(scanner))) {
            System.out.println("Success: payment accepted.");
        } else {
            System.out.println("Error: payment rejected. The amount must be positive"
                    + " and not greater than the balance.");
        }
        printBalance(patient);
    }

    private static void updateSpecialization(Scanner scanner, Doctor[] doctors) {
        System.out.print("Doctor ID: ");
        Doctor doctor = (Doctor) findById(doctors, readInt(scanner));
        if (doctor == null) {
            System.out.println("Error: doctor with this ID was not found.");
            return;
        }
        System.out.print("New specialization: ");
        String specialization = scanner.hasNextLine() ? scanner.nextLine().trim() : "";
        if (doctor.setSpecialization(specialization)) {
            System.out.println("Success: specialization is now " + doctor.getSpecialization() + ".");
        } else {
            System.out.println("Error: specialization cannot be blank. Nothing was changed.");
        }
    }

    private static void printBalance(Patient patient) {
        System.out.println("Current balance of " + patient.getName() + ": "
                + String.format(Locale.US, "%.2f", patient.getOutstandingBalance()));
    }

    /** Returns null if nobody in the array has this ID. */
    private static Person findById(Person[] people, int id) {
        for (Person person : people) {
            if (person.hasId(id)) {
                return person;
            }
        }
        return null;
    }

    // ---------- Safe input ----------

    /** Reads one line with an integer; returns -1 (never a valid ID or option) if it is not one. */
    private static int readInt(Scanner scanner) {
        int value = scanner.hasNextInt() ? scanner.nextInt() : INVALID_NUMBER;
        skipRestOfLine(scanner);
        return value;
    }

    /** Reads one line with a number; returns NaN if it is not one, and Patient rejects NaN. */
    private static double readDouble(Scanner scanner) {
        double value = scanner.hasNextDouble() ? scanner.nextDouble() : Double.NaN;
        skipRestOfLine(scanner);
        return value;
    }

    private static void skipRestOfLine(Scanner scanner) {
        if (scanner.hasNextLine()) {
            scanner.nextLine();
        }
    }
}
