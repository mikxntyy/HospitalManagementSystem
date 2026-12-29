package hospital;

import java.util.Locale;

public class Doctor extends Person {
    private String specialization = "Not assigned";
    private double salary = 0;

    public Doctor() {
        super();
    }

    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        if (isSpecializationValid(specialization)) {
            this.specialization = specialization;
        }
        if (isSalaryValid(salary)) {
            this.salary = salary;
        }
    }

    public String getSpecialization() {
        return specialization;
    }

    public boolean setSpecialization(String specialization) {
        if (isSpecializationValid(specialization)) {
            this.specialization = specialization;
            return true;
        }
        return false;
    }

    public double getSalary() {
        return salary;
    }

    public boolean setSalary(double salary) {
        if (isSalaryValid(salary)) {
            this.salary = salary;
            return true;
        }
        return false;
    }

    /** Badge number, built from the protected id of Person. */
    public String getBadgeNumber() {
        return String.format("DOC-%03d", id);
    }

    /** Package-private: a short text without salary, used by Appointment. */
    String shortLabel() {
        return "Dr. " + getName() + " - " + specialization + " (" + getBadgeNumber() + ")";
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.printf(Locale.US, "    doctor, %s, specialization: %s, salary: %.2f KZT%n",
                getBadgeNumber(), specialization, salary);
    }

    @Override
    public String toString() {
        return "Doctor " + super.toString() + ", specialization: " + specialization
                + ", salary: " + salary;
    }

    private boolean isSpecializationValid(String value) {
        return value != null && !value.isBlank();
    }

    private boolean isSalaryValid(double value) {
        return Double.isFinite(value) && value >= 0;
    }
}
