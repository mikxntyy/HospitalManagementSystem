package hospital;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Patients: parameterized and no-argument constructors
        Patient sanzhar = new Patient("Sanzhar Bekov", 28, "Knee injury", 5000);
        Patient olga = new Patient("Olga Smirnova", 61, "Hypertension", 8400);
        Patient madina = new Patient();
        madina.setName("Madina Zhaksybek");
        madina.setAge(19);
        madina.setDiagnosis("Skin allergy");

        // Doctors: parameterized and no-argument constructors
        Doctor yerlan = new Doctor("Yerlan Tulegenov", 50, "Traumatology", 720000);
        Doctor irina = new Doctor("Irina Volkova", 44, "General Medicine", 540000);
        Doctor askar = new Doctor();
        askar.setName("Askar Nurlanov");
        askar.setAge(35);
        askar.setSpecialization("Dermatology");
        askar.setSalary(495000);

        Department surgery = new Department("Surgery", 2);
        surgery.addDoctor(yerlan);
        Department outpatient = new Department("Outpatient Clinic", 3);
        outpatient.addDoctor(irina);
        outpatient.addDoctor(askar);

        Person[] people = {sanzhar, olga, madina, yerlan, irina, askar};
        Department[] departments = {surgery, outpatient};
        Appointment[] appointments = {
                new Appointment(sanzhar, yerlan, "18.01.2027", "10:00", "12A"),
                new Appointment(olga, irina, "18.01.2027", "12:30", "7"),
                new Appointment(madina, askar, "20.01.2027", "16:45", "21")
        };

        System.out.println("== One Person[] array, different displayInfo() ==");
        for (Person person : people) {
            person.displayInfo();
        }

        System.out.println("\n== toString() ==");
        System.out.println(sanzhar);
        System.out.println(yerlan);

        System.out.println("\n== The appointment refers to the same doctor object ==");
        System.out.println("before: " + appointments[1]);
        irina.setSpecialization("Cardiology");
        System.out.println("after:  " + appointments[1]);

        Hospital hospital = new Hospital(people, departments, appointments);
        new ConsoleMenu(hospital, new Scanner(System.in)).run();
    }
}
