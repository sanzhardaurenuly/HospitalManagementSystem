public class AppointmentDetails {
    private String date;
    private String time;
    private String room;
    public AppointmentDetails(String date, String time, String room) {
        this.date = validOrDefault(date);
        this.time = validOrDefault(time);
        this.room = validOrDefault(room);
    }
    private static String validOrDefault(String text) {
        if (text == null || text.isBlank()) {
            return "Not assigned";
        }
        return text;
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
        return "Date: " + date + ", Time: " + time + ", Room: " + room;
    }
}
