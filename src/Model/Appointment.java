package Model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

public class Appointment implements Serializable {

    private final String id;
    private final String title;
    private final LocalDate date;
    private final LocalTime time;
    private final String note;
    private final boolean important;
    private final boolean complete;
    // Representation Invariant (RI):
    // id != null && !id.isEmpty()
    // title != null && !title.isEmpty()
    // date != null
    // time != null
    // note may be null or empty
    // important and complete are boolean values

    // Abstraction Function (AF):
    // AF(id, title, date, time, note, important, complete) =
    //   represents a real-world appointment scheduled at a specific date and time
    //   with associated metadata: title, optional note, and flags important and complete.

    public Appointment(String id, String title, LocalDate date, LocalTime time,
                       String note, boolean important, boolean complete) {

        if (id == null || id.isEmpty() ||
                title == null || title.isEmpty() ||
                date == null || time == null) {

            throw new IllegalArgumentException("Appointment required fields cannot be null or empty.");
        }

        this.id = id;
        this.title = title;
        this.date = date;
        this.time = time;
        this.note = note;
        this.important = important;
        this.complete = complete;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public LocalDate getDate() { return date; }
    public LocalTime getTime() { return time; }
    public String getNote() { return note; }
    public boolean isImportant() { return important; }
    public boolean isComplete() { return complete; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Appointment)) return false;
        Appointment that = (Appointment) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

