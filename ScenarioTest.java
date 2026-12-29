package hospital;

/** Checks the scenarios from the assignment. No libraries are needed. */
public class ScenarioTest {
    private static int total = 0;
    private static int passed = 0;

    public static void main(String[] args) {
        System.out.println("1. Unique IDs");
        Person[] people = {new Patient(), new Doctor(), new Patient("Ann", 20, "Flu", 0),
                new Doctor("Bob", 40, "Surgery", 100)};
        for (int i = 1; i < people.length; i++) {
            expect("next ID after " + people[i - 1].getId(), people[i - 1].getId() + 1, people[i].getId());
        }

        System.out.println("2. Invalid constructor input");
        Patient wrongPatient = new Patient("", -1, " ", Double.NaN);
        expect("name", "Unknown", wrongPatient.getName());
        expect("age", 0, wrongPatient.getAge());
        expect("diagnosis", "Not assigned", wrongPatient.getDiagnosis());
        expect("balance", 0.0, wrongPatient.getOutstandingBalance());
        Doctor wrongDoctor = new Doctor(null, 121, null, -500);
        expect("specialization", "Not assigned", wrongDoctor.getSpecialization());
        expect("salary", 0.0, wrongDoctor.getSalary());

        System.out.println("3. Invalid setter input");
        Doctor doctor = new Doctor("Irina", 44, "Therapy", 900);
        expect("setName(null)", false, doctor.setName(null));
        expect("setAge(121)", false, doctor.setAge(121));
        expect("setSalary(Infinity)", false, doctor.setSalary(Double.POSITIVE_INFINITY));
        expect("setSpecialization(blank)", false, doctor.setSpecialization("  "));
        expect("state is the same", "Irina 44 900.0 Therapy", doctor.getName() + " "
                + doctor.getAge() + " " + doctor.getSalary() + " " + doctor.getSpecialization());

        System.out.println("4. Balance");
        Patient patient = new Patient("Sanzhar", 28, "Injury", 5000);
        patient.addCharge(2000);
        expect("5000 + charge 2000", 7000.0, patient.getOutstandingBalance());
        patient.payBill(3000);
        expect("7000 - payment 3000", 4000.0, patient.getOutstandingBalance());
        expect("payment 5000 from 4000", false, patient.payBill(5000));
        for (double amount : new double[]{0, -1, Double.NaN, Double.POSITIVE_INFINITY}) {
            expect("charge " + amount, false, patient.addCharge(amount));
            expect("payment " + amount, false, patient.payBill(amount));
        }
        expect("balance after rejections", 4000.0, patient.getOutstandingBalance());
        Patient huge = new Patient("Max", 30, "Flu", Double.MAX_VALUE);
        expect("charge makes balance infinite", false, huge.addCharge(Double.MAX_VALUE));

        System.out.println("5. Relationships");
        Department department = new Department("Clinic", 1);
        expect("add a doctor", true, department.addDoctor(doctor));
        expect("add the same doctor again", false, department.addDoctor(doctor));
        expect("add to a full department", false, department.addDoctor(wrongDoctor));
        Appointment appointment = new Appointment(patient, doctor, "18.01.2027", "10:00", " ");
        expect("same doctor object", true, appointment.getDoctor() == doctor);
        doctor.setSpecialization("Cardiology");
        expect("new specialization and default room",
                "18.01.2027 at 10:00, room Not assigned: Sanzhar -> Dr. Irina - Cardiology ("
                        + doctor.getBadgeNumber() + ")", appointment.toString());

        System.out.println("6. Search");
        Hospital hospital = new Hospital(new Person[]{patient, doctor},
                new Department[]{department}, new Appointment[]{appointment});
        expect("find patient", true, hospital.findPatient(patient.getId()) == patient);
        expect("doctor ID is not a patient", true, hospital.findPatient(doctor.getId()) == null);
        expect("unknown ID", true, hospital.findPerson(9999) == null);

        System.out.println("Passed " + passed + " of " + total);
    }

    private static void expect(String what, Object expected, Object actual) {
        total++;
        String status = "FAILED";
        if (expected.equals(actual)) {
            passed++;
            status = "ok";
        }
        System.out.println("   [" + status + "] " + what + ": expected " + expected + ", got " + actual);
    }
}
