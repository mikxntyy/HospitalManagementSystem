package hospital;

/** Aggregation: doctors are created elsewhere and only added to the department. */
public class Department {
    private String name = "Unknown";
    private final Doctor[] doctors;
    private int doctorCount = 0;

    public Department(String name, int capacity) {
        if (isNameValid(name)) {
            this.name = name;
        }
        this.doctors = new Doctor[Math.max(capacity, 0)];
    }

    public String getName() {
        return name;
    }

    public int getDoctorCount() {
        return doctorCount;
    }

    /** Rejects null, a doctor who is already here, and any doctor when there is no free place. */
    public boolean addDoctor(Doctor doctor) {
        if (doctor == null || hasDoctor(doctor) || doctorCount == doctors.length) {
            return false;
        }
        doctors[doctorCount] = doctor;
        doctorCount++;
        return true;
    }

    public boolean hasDoctor(Doctor doctor) {
        for (int i = 0; i < doctorCount; i++) {
            if (doctors[i] == doctor) {
                return true;
            }
        }
        return false;
    }

    public void displayInfo() {
        System.out.println("## " + name + " (" + doctorCount + " of " + doctors.length + " places)");
        for (int i = 0; i < doctorCount; i++) {
            doctors[i].displayInfo();
        }
    }

    @Override
    public String toString() {
        return name + ", doctors: " + doctorCount;
    }

    private boolean isNameValid(String value) {
        return value != null && !value.isBlank();
    }
}
