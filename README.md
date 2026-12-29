# HospitalManagementSystem

Console program in Java that stores patients, doctors, departments and appointments of a small hospital. It was written to practise data abstraction and object relationships.

## Structure

```
src/hospital/
  Person.java              superclass with ID, name and age
  Patient.java             diagnosis and balance, implements Billable
  Doctor.java              specialization and salary
  Billable.java            interface: addCharge, payBill
  Department.java          group of existing doctors
  Appointment.java         visit of a patient to a doctor
  AppointmentDetails.java  date, time, room
  Hospital.java            stores all objects and searches by ID
  ConsoleMenu.java         menu and keyboard input
  Main.java                creates the objects and starts the menu
  ScenarioTest.java        checks for the test scenarios
docs/
  class-diagram.png        UML class diagram
  TEST_REPORT.md           input, expected and actual results
```

## Running

You need JDK 17 or newer.

- **IntelliJ IDEA:** open the project folder, mark `src` as *Sources Root* if it is not marked yet, run `hospital.Main`.
- **Command line** (from the project root):

```bash
javac -d out src/hospital/*.java
java -cp out hospital.Main
```

To run the checks: `java -cp out hospital.ScenarioTest`

The program first prints three short demonstrations and then opens the menu. Options 1-4 display data, 5 finds a person, 6 and 7 change a patient's balance, 8 changes a doctor's specialization, 0 exits.

## Design notes

**Who extends whom.** The direct superclass of `Patient` and `Doctor` is `Person`. `Person` has no `extends`, so its superclass is `Object`, which makes `Object` the indirect superclass of `Patient` and `Doctor`. All three classes override `toString()` from `Object`.

**How objects are connected.**

| Relationship | Where | Why |
|---|---|---|
| Aggregation | `Department` and `Doctor` | `addDoctor` receives a ready doctor, who can exist without a department |
| Association | `Appointment` and `Patient`, `Doctor` | The appointment only keeps references to them |
| Composition | `Appointment` and `AppointmentDetails` | The details are created in the appointment's constructor and are never given outside |
| Aggregation | `Hospital` and people, departments, appointments | They are created in `Main` and passed in |

**Protection of data.** Fields are private except the protected `id`, which subclasses use to build card and badge numbers. Setters return `false` and change nothing when the value is wrong. The balance has no setter. `Doctor.shortLabel()` is package-private, because only `Appointment` needs it.

## Class diagram

![Class diagram](docs/class-diagram.png)

## Tests

See [docs/TEST_REPORT.md](docs/TEST_REPORT.md).
