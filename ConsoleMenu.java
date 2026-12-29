package hospital;

import java.util.Locale;
import java.util.Scanner;

/** Talks to the user. All rules about data stay in the domain classes. */
public class ConsoleMenu {
    private final Hospital hospital;
    private final Scanner input;

    public ConsoleMenu(Hospital hospital, Scanner input) {
        this.hospital = hospital;
        this.input = input;
    }

    public void run() {
        String choice;
        do {
            printOptions();
            choice = input.hasNextLine() ? input.nextLine().trim() : "0";
            handle(choice);
        } while (!choice.equals("0"));
    }

    private void printOptions() {
        System.out.println();
        System.out.println("---------------- MENU ----------------");
        System.out.println(" 1. All patients       5. Find by ID");
        System.out.println(" 2. All doctors        6. Add a charge");
        System.out.println(" 3. Departments        7. Pay a bill");
        System.out.println(" 4. Appointments       8. Change a doctor's specialization");
        System.out.println(" 0. Exit");
        System.out.print("> ");
    }

    private void handle(String choice) {
        switch (choice) {
            case "1" -> hospital.displayPatients();
            case "2" -> hospital.displayDoctors();
            case "3" -> hospital.displayDepartments();
            case "4" -> hospital.displayAppointments();
            case "5" -> findPerson();
            case "6" -> changeBalance(true);
            case "7" -> changeBalance(false);
            case "8" -> changeSpecialization();
            case "0" -> System.out.println("The program is closed.");
            default -> System.out.println("[ERROR] There is no such option. Enter a number from 0 to 8.");
        }
    }

    private void findPerson() {
        Person person = hospital.findPerson(askId("Person ID: "));
        if (person == null) {
            System.out.println("[ERROR] No person with this ID.");
            return;
        }
        person.displayInfo();
    }

    private void changeBalance(boolean isCharge) {
        Patient patient = hospital.findPatient(askId("Patient ID: "));
        if (patient == null) {
            System.out.println("[ERROR] No patient with this ID.");
            return;
        }
        double amount = askAmount("Amount: ");
        boolean done = isCharge ? patient.addCharge(amount) : patient.payBill(amount);
        if (done) {
            System.out.println(isCharge ? "[OK] Charge added." : "[OK] Payment accepted.");
        } else {
            System.out.println(isCharge
                    ? "[ERROR] Rejected: enter a positive number."
                    : "[ERROR] Rejected: enter a positive number not greater than the balance.");
        }
        System.out.printf(Locale.US, "Balance: %.2f KZT%n", patient.getOutstandingBalance());
    }

    private void changeSpecialization() {
        Doctor doctor = hospital.findDoctor(askId("Doctor ID: "));
        if (doctor == null) {
            System.out.println("[ERROR] No doctor with this ID.");
            return;
        }
        if (doctor.setSpecialization(askLine("New specialization: "))) {
            System.out.println("[OK] Updated: " + doctor);
        } else {
            System.out.println("[ERROR] Specialization must not be blank.");
        }
    }

    private String askLine(String question) {
        System.out.print(question);
        return input.hasNextLine() ? input.nextLine().trim() : "";
    }

    /** Returns 0 for text that is not an integer. IDs start at 1, so 0 is never found. */
    private int askId(String question) {
        Scanner line = new Scanner(askLine(question));
        return line.hasNextInt() ? line.nextInt() : 0;
    }

    /** Returns 0 for text that is not a number. Patient rejects a zero amount. */
    private double askAmount(String question) {
        Scanner line = new Scanner(askLine(question)).useLocale(Locale.US);
        return line.hasNextDouble() ? line.nextDouble() : 0;
    }
}
