import java.util.ArrayList;

public class Hospital {

    private ArrayList<Appointment> appointments = new ArrayList<>();

    public void addAppointment(Appointment appt) {
        appointments.add(appt);
    }

    public void showAllAppointments() {
        for (Appointment a : appointments) {
            a.showAppointment();
            System.out.println("-------------------");
        }
    }
}