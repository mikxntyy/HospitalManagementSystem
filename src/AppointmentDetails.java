package hospital;

/** Composition part: exists only inside its Appointment. */
public class AppointmentDetails {
    private final String date;
    private final String time;
    private final String room;

    public AppointmentDetails(String date, String time, String room) {
        this.date = textOrDefault(date);
        this.time = textOrDefault(time);
        this.room = textOrDefault(room);
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public String getRoom() {
        return room;
    }

    @Override
    public String toString() {
        return date + " at " + time + ", room " + room;
    }

    private static String textOrDefault(String value) {
        return value == null || value.isBlank() ? "Not assigned" : value;
    }
}
