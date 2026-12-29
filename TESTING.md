# Test evidence

All scenarios were executed on JDK 21. Raw program output:

- [unit-test-output.txt](unit-test-output.txt) - output of `HospitalTest`
- [menu-test-output.txt](menu-test-output.txt) - one full menu session in `Main` (the typed input is not echoed there; it is listed below in the same order)

## Required scenarios

| # | Scenario | Input | Expected result | Actual result | Status |
|---|---|---|---|---|---|
| 1 | Create patient and doctor objects | 2 patients and 2 doctors, both constructor types | Unique IDs across both subclasses | All IDs are different; in `Main` patients get 1-3, doctors 4-6 | PASS |
| 2 | Invalid constructor values | `new Patient("  ", 121, null, -1)`, `new Doctor(null, -1, "", NaN)` | Safe defaults | Name `Unknown`, age `0`, diagnosis and specialization `Not assigned`, money `0.0` | PASS |
| 3 | Invalid setter values | `setName(" ")`, `setAge(-5)`, `setSalary(-1)` | Existing value unchanged | Each returned `false`; name, age and salary unchanged | PASS |
| 4 | Charge 2000 to balance 5000 | Menu: `6`, `1`, `2000` | Balance becomes 7000 | `Current balance of Aruzhan Seitkali: 7000.00` | PASS |
| 5 | Pay 3000 from balance 7000 | Menu: `7`, `1`, `3000` | Balance becomes 4000 | `Current balance of Aruzhan Seitkali: 4000.00` | PASS |
| 6 | Pay 5000 from balance 4000 | Menu: `7`, `1`, `5000` | Rejected; balance unchanged | `Error: payment rejected...`, balance `4000.00` | PASS |
| 7 | Zero, negative or nonfinite amount | Menu: `6`, `1`, then `0` / `-50` / `NaN` / `abc` | Rejected; balance unchanged | `Error: charge rejected...` each time, balance `4000.00` | PASS |
| 8 | Unknown ID | Menu: `5`, `99` | Error message; menu continues | `Error: person with this ID was not found.`, menu shown again | PASS |
| 9 | Find an existing person | Menu: `5`, `4` | Doctor with ID 4 | Marat Ospanov displayed | PASS |
| 10 | Doctor ID used as a patient ID | Menu: `6`, `4` | Error message; menu continues | `Error: patient with this ID was not found.` | PASS |
| 11 | Invalid menu input | Menu: `abc`, then `9` | Error message; menu continues | `Error: choose a number from 0 to 8.` both times | PASS |
| 12 | Update a doctor specialization | Menu: `8`, `4`, `Interventional Cardiology` | Appointment displays the updated value | Option `4` shows `Interventional Cardiology` for this doctor | PASS |
| 13 | Blank specialization | Menu: `8`, `4`, empty line | Rejected; value unchanged | `Error: specialization cannot be blank. Nothing was changed.` | PASS |
| 14 | Display departments and appointments | Menu: `3`, then `4` | Correct linked objects and owned details | Correct doctors, patients, date, time and room displayed | PASS |
| 15 | Select Exit | Menu: `0` | Application terminates normally | `Goodbye!`, exit code 0 | PASS |

`HospitalTest` also checks infinite amounts and a charge that would overflow the balance to infinity.
