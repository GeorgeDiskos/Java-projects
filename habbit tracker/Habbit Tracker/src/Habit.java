import java.io.Serializable;
import java.util.Locale;
import java.util.Objects;

public class Habit implements Serializable {
    private static final long serialVersionUID = 1L;
    private String title;
    private String dayText;
    private int dayOfWeek; // 1=Sunday ... 7=Saturday
    private String timeText; // keep what user typed (e.g., "10:30" or "10.30")
    private String notes;

    public Habit(String title, String dayText, String timeText, String notes) {
        setTitle(title);
        setDayText(dayText);
        setTimeText(timeText);
        setNotes(notes);
    }

    public String getTitle() {
        return title;
    }

    public final void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Ο τίτλος είναι υποχρεωτικός");
        }
        this.title = title.trim();
    }

    public String getDayText() {
        return dayText;
    }

    public int getDayOfWeek() {
        return dayOfWeek;
    }

    public final void setDayText(String dayText) {
        if (dayText == null || dayText.trim().isEmpty()) {
            throw new IllegalArgumentException("Η μέρα είναι υποχρεωτική");
        }
        this.dayText = dayText.trim();
        this.dayOfWeek = parseDayToNumber(this.dayText);
    }

    public String getTimeText() {
        return timeText;
    }

    public final void setTimeText(String timeText) {
        this.timeText = timeText == null ? "" : timeText.trim();
    }

    public String getNotes() {
        return notes;
    }

    public final void setNotes(String notes) {
        this.notes = notes == null ? "" : notes.trim();
    }

    private static int parseDayToNumber(String input) {
        String s = input.trim().toLowerCase(Locale.ROOT);
        // Accept Greek and English day names, plus numbers 1-7
        // Sunday=1 ... Saturday=7
        if (s.matches("[1-7]")) {
            return Integer.parseInt(s);
        }
        switch (s) {
            case "κυριακη":
            case "κυριακή":
            case "sunday":
            case "sun":
                return 1;
            case "δευτερα":
            case "δευτέρα":
            case "monday":
            case "mon":
                return 2;
            case "τριτη":
            case "τρίτη":
            case "tuesday":
            case "tue":
                return 3;
            case "τεταρτη":
            case "τετάρτη":
            case "wednesday":
            case "wed":
                return 4;
            case "πεμπτη":
            case "πέμπτη":
            case "thursday":
            case "thu":
                return 5;
            case "παρασκευη":
            case "παρασκευή":
            case "friday":
            case "fri":
                return 6;
            case "σαββατο":
            case "σάββατο":
            case "saturday":
            case "sat":
                return 7;
        }
        throw new IllegalArgumentException("Μη έγκυρη μέρα: " + input);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Habit)) return false;
        Habit habit = (Habit) o;
        return dayOfWeek == habit.dayOfWeek &&
                Objects.equals(title.toLowerCase(Locale.ROOT), habit.title.toLowerCase(Locale.ROOT)) &&
                Objects.equals(timeText, habit.timeText);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title.toLowerCase(Locale.ROOT), dayOfWeek, timeText);
    }

    @Override
    public String toString() {
        // For list rendering: show original day text and time as typed
        String time = (timeText == null || timeText.isEmpty()) ? "" : (" " + timeText);
        return title + " - " + dayText + time;
    }
}

