/** Composition part: created and owned only by an Appointment. */
public class AppointmentDetails {
    private static final String DEFAULT_VALUE = "Not assigned";

    private String date;
    private String time;
    private String room;

    public AppointmentDetails(String date, String time, String room) {
        this.date = isValidText(date) ? date : DEFAULT_VALUE;
        this.time = isValidText(time) ? time : DEFAULT_VALUE;
        this.room = isValidText(room) ? room : DEFAULT_VALUE;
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

    /** Changes all three values, or none of them if any value is blank. */
    public boolean update(String date, String time, String room) {
        if (!isValidText(date) || !isValidText(time) || !isValidText(room)) {
            return false;
        }
        this.date = date;
        this.time = time;
        this.room = room;
        return true;
    }

    @Override
    public String toString() {
        return "Date: " + date + " | Time: " + time + " | Room: " + room;
    }

    private static boolean isValidText(String text) {
        return text != null && !text.isBlank();
    }
}
