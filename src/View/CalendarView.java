package View;

import Model.Observer;
import Model.AppointmentManager;

public class CalendarView implements Observer {

    public CalendarView() {
        AppointmentManager.getInstance().registerObserver(this);
    }

    @Override
    public void update() {
        System.out.println("Appointments updated. Refreshing view...");

        AppointmentManager.getInstance().getAllAppointments().forEach(a ->
                System.out.println(a.getId() + ": " + a.getTitle() + " at " + a.getDate() + " " + a.getTime())
        );
    }
}
