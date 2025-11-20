import Controller.CalendarController;
import Model.Appointment;
import Model.AppointmentManager;
import View.CalendarGUI;
import View.CalendarView;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        new CalendarView();

        CalendarController controller = new CalendarController();

        // Add appointments
        controller.createNewAppointment("1", "Meeting", "2025-11-19", "09:00", "Project discussion");
        controller.createNewAppointment("2", "Dentist", "2025-11-20", "14:30", "Routine checkup");
        controller.createNewAppointment("3", "Gym", "2025-11-21", "18:00", "Workout session");

        // Find appointment by keyword
        System.out.println("=== Find Appointment by Keyword 'Gym' ===");
        List<Appointment> results = AppointmentManager.getInstance().findAppointmentsByKeyword("Gym");
        for (Appointment a : results) {
            System.out.println(
                    "ID: " + a.getId() +
                            ", Title: " + a.getTitle() +
                            ", Date: " + a.getDate() +
                            ", Time: " + a.getTime() +
                            ", Note: " + a.getNote() +
                            ", Important: " + a.isImportant() +
                            ", Complete: " + a.isComplete()
            );
        }

        // Get all appointments
        System.out.println("\n=== All Appointments ===");
        for (Appointment a : AppointmentManager.getInstance().getAllAppointments())
            System.out.println(a.getId() + ": " + a.getTitle() + " at " + a.getDate() + " " + a.getTime());

        // Update appointment
        System.out.println("\n=== Update Appointment ID=3 ===");
        Appointment updated = new Appointment("3", "Gym - Updated", LocalDate.parse("2025-11-21"),
                LocalTime.parse("19:00"), "Workout session updated", true, false);
        controller.updateAppointment(updated);

        // Delete appointment
        System.out.println("\n=== Delete Appointment ID=1 ===");
        controller.deleteAppointment("1");

        // Appointments after deletion
        System.out.println("\n=== Appointments After Deletion ===");
        for (Appointment a : AppointmentManager.getInstance().getAllAppointments())
            System.out.println(a.getId() + ": " + a.getTitle() + " at " + a.getDate() + " " + a.getTime());

        // Find appointments by date
        System.out.println("\n=== Find Appointments by Date 2025-11-20 ===");
        LocalDate searchDate = LocalDate.parse("2025-11-20");
        List<Appointment> byDate = AppointmentManager.getInstance().findAppointmentsByDate(searchDate);
        for (Appointment a : byDate)
            System.out.println("Found: " + a.getTitle());

        new CalendarGUI();

    }
}

