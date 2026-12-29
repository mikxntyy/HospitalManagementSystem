package hospital;

import java.util.Objects;

/** Association with Patient and Doctor, composition with AppointmentDetails. */
public class Appointment {
    private final Patient patient;
    private final Doctor doctor;
    private final AppointmentDetails details;

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        this.patient = Objects.requireNonNull(patient, "patient is required");
        this.doctor = Objects.requireNonNull(doctor, "doctor is required");
        this.details = new AppointmentDetails(date, time, room);
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void displayInfo() {
        System.out.println("* " + details);
        System.out.println("    Patient: " + patient.getName() + ", " + patient.getCardNumber()
                + ", diagnosis: " + patient.getDiagnosis());
        System.out.println("    Doctor:  " + doctor.shortLabel());
    }

    @Override
    public String toString() {
        return details + ": " + patient.getName() + " -> " + doctor.shortLabel();
    }
}
