package hospital;

/** Keeps the objects of the application together and searches them by ID. */
public class Hospital {
    private final Person[] people;
    private final Department[] departments;
    private final Appointment[] appointments;

    public Hospital(Person[] people, Department[] departments, Appointment[] appointments) {
        this.people = people.clone();
        this.departments = departments.clone();
        this.appointments = appointments.clone();
    }

    public void displayPatients() {
        for (Person person : people) {
            if (person instanceof Patient) {
                person.displayInfo();
            }
        }
    }

    public void displayDoctors() {
        for (Person person : people) {
            if (person instanceof Doctor) {
                person.displayInfo();
            }
        }
    }

    public void displayDepartments() {
        for (Department department : departments) {
            department.displayInfo();
        }
    }

    public void displayAppointments() {
        for (Appointment appointment : appointments) {
            appointment.displayInfo();
        }
    }

    /** Returns null if the ID does not exist. */
    public Person findPerson(int id) {
        for (Person person : people) {
            if (person.getId() == id) {
                return person;
            }
        }
        return null;
    }

    /** Returns null if the ID does not exist or belongs to a doctor. */
    public Patient findPatient(int id) {
        Person person = findPerson(id);
        return person instanceof Patient ? (Patient) person : null;
    }

    /** Returns null if the ID does not exist or belongs to a patient. */
    public Doctor findDoctor(int id) {
        Person person = findPerson(id);
        return person instanceof Doctor ? (Doctor) person : null;
    }
}
