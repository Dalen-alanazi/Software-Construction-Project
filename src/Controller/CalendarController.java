package Controller;

import Model.Appointment;
import Model.AppointmentManager;

import java.time.LocalDate;
import java.time.LocalTime;

public class CalendarController {

    private AppointmentManager manager = AppointmentManager.getInstance();

    public void createNewAppointment(String id, String title, String dateStr, String timeStr, String note) {
        LocalDate date = LocalDate.parse(dateStr);
        LocalTime time = LocalTime.parse(timeStr);
        Appointment a = new Appointment(id, title, date, time, note, false, false);
        manager.addAppointment(a);
    }

    // Method for updating an existing appointment
    public void updateAppointment(Appointment updated) {
        manager.deleteAppointment(updated.getId());
        manager.addAppointment(updated);
    }

    public void deleteAppointment(String id) {
        manager.deleteAppointment(id);
    }
}


