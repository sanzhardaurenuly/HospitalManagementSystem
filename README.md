# HospitalManagementSystem

A Java console application that manages patients, doctors, departments and appointments of a hospital.
Assignment 2: Data Abstraction and Object Relationships.

## How to run

**IntelliJ IDEA:** open the project folder and run `src/Main.java`.

**Terminal** (Java 11 or newer, from the project root):

```
javac -d out src/*.java
java -cp out Main
```

To run the test scenarios: `java -cp out TestScenarios`

## Project structure

| File | Role |
|---|---|
| `Person` | Superclass: id, name, age |
| `Patient` | Extends `Person`, implements `Billable`: diagnosis, outstanding balance |
| `Doctor` | Extends `Person`: specialization, salary |
| `Billable` | Interface with `addCharge` and `payBill` |
| `Department` | Aggregation: array of existing doctors |
| `Appointment` | Association: references to an existing patient and doctor |
| `AppointmentDetails` | Composition: date, time, room; created inside `Appointment` |
| `Main` | Creates the objects, shows a short demo, runs the menu |
| `TestScenarios` | Prints the actual results of the test scenarios |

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

## OOP concepts

- **Encapsulation:** fields are private (only `id` is protected). Setters check the value and return `false` without changing the object if it is invalid. The patient balance has no setter and changes only through `addCharge` and `payBill`.
- **Direct and indirect superclasses:** `Person` is the direct superclass of `Patient` and `Doctor`. `Person` itself extends `Object`, so `Object` is their indirect superclass. `toString()` comes from `Object` and is overridden in the classes.
- **Access modifiers:** `Patient` and `Doctor` use the protected `id` directly in `displayInfo()`, but read the private `name` and `age` through getters. `Person.hasId()` is package-private and is called from `Main`.
- **Overriding through a common reference:** `Main` stores patients and doctors in one `Person[]` array and calls `displayInfo()` for each element.
- **Aggregation:** doctors are created outside `Department` and exist without it. One doctor belongs to two departments.
- **Association:** `Appointment` only stores references, so a changed specialization is visible in the appointment.
- **Composition:** `Appointment` creates its own `AppointmentDetails` and keeps it in a private final field.

## UML class diagram

![UML class diagram](docs/uml-class-diagram.png)

## Tests

Scenarios marked (T) are run by `TestScenarios`; its full output is in [docs/test-output.txt](docs/test-output.txt). Scenarios marked (M) are entered in the menu of `Main`.

| Scenario | Input | Expected result | Actual result |
|---|---|---|---|
| Create patient and doctor objects (T) | Patient, Doctor, Patient, Doctor | Unique IDs across both subclasses | IDs 1, 2, 3, 4 |
| Invalid constructor input (T) | `new Doctor("   ", 150, "", -100)` | Safe defaults | Unknown, 0, Not assigned, 0.0 |
| Invalid setters (T) | name `""`, age 121, salary Infinity | Existing values unchanged | `false false false`, doctor unchanged |
| Charge 2000 to balance 5000 (M) | `6`, ID `1`, `2000` | Balance becomes 7000 | Success, balance 7000.0 |
| Pay 3000 from balance 7000 (M) | `7`, ID `1`, `3000` | Balance becomes 4000 | Success, balance 4000.0 |
| Pay 5000 from balance 4000 (M) | `7`, ID `1`, `5000` | Rejected, balance unchanged | Rejected, balance 4000.0 |
| Zero, negative, nonfinite amount (T) | 0, -50, NaN, Infinity | Rejected, balance unchanged | All rejected, balance 4000.0 |
| Charge that overflows the balance (T) | `Double.MAX_VALUE` added to `Double.MAX_VALUE` | Rejected, balance stays finite | Rejected, balance finite |
| Update a doctor specialization (M) | `8`, ID `4`, `Cardiac Surgery`, then `4` | Appointment displays the updated value | Appointment shows Cardiac Surgery |
| Blank specialization (M) | `8`, ID `4`, spaces | Rejected, value unchanged | Error, still Cardiology |
| Display departments and appointments (M) | `3`, then `4` | Correct linked objects and owned details | Correct doctors, patients, date, time and room |
| Unknown ID (M) | `5`, ID `77` | Error message, menu continues | "person with ID 77 not found", menu continues |
| Invalid menu input (M) | `abc`, then `99` | Error message, menu continues | "enter a whole number", "there is no such option", menu continues |
| Select Exit (M) | `0` | Application terminates normally | "Goodbye!", exit code 0 |
