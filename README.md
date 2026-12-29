# Hospital Management System

A Java console application for a small hospital: patients, doctors, departments and appointments.
The project demonstrates encapsulation, inheritance, method overriding, an interface, association, aggregation and composition.

## How to run

Requires JDK 17 or newer.

**IntelliJ IDEA:** open the project folder, make sure `src` is marked as *Sources Root*, then run `Main`.

**Terminal**, from the project root:

```bash
javac -d out src/*.java
java -cp out Main
```

Run the automated checks:

```bash
java -cp out HospitalTest
```

## Menu

| Option | Action |
|---|---|
| 1 | Display all patients |
| 2 | Display all doctors |
| 3 | Display departments and their doctors |
| 4 | Display appointments and their details |
| 5 | Find a person by ID |
| 6 | Add a patient charge |
| 7 | Pay a patient bill |
| 8 | Update a doctor's specialization |
| 0 | Exit |

Use `.` as the decimal separator in amounts.

## Classes

| Class | Purpose |
|---|---|
| `Person` | Superclass: ID, name, age |
| `Patient` | Extends `Person`, implements `Billable`: diagnosis and balance |
| `Doctor` | Extends `Person`: specialization and salary |
| `Billable` | Interface with `addCharge` and `payBill` |
| `Department` | Groups existing doctors |
| `Appointment` | Connects a patient and a doctor, owns the details |
| `AppointmentDetails` | Date, time and room |
| `Main` | Sample objects, demonstrations and console menu |
| `HospitalTest` | Automated checks without external libraries |

## Object relationships

- **Inheritance:** `Person` is the direct superclass of `Patient` and `Doctor`. `Object` is their indirect superclass, because `Person` itself extends `Object`. `toString()` is an overridden `Object` method.
- **Interface realization:** `Patient` implements `Billable`.
- **Aggregation:** `Department` receives doctors created outside of it. They exist without the department.
- **Association:** `Appointment` stores references to an existing `Patient` and `Doctor`, so a changed specialization is visible in the appointment.
- **Composition:** `Appointment` creates its own `AppointmentDetails` and keeps it in a `private final` field.

## Access modifiers

- `private` - object state and validation helpers.
- `protected` - `Person.id`, used directly in `getPatientCode()` and `getDoctorCode()`.
- package-private - `Person.hasId()`, called from `Main` when searching by ID.
- `public` - methods that other classes use to work with an object.

## UML class diagram

![UML class diagram](docs/uml-class-diagram.png)

## Testing

Inputs, expected results and actual results are in [docs/TESTING.md](docs/TESTING.md).
