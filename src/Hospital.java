import java.util.ArrayList;

public class Hospital {

    private ArrayList<Appointment> appointments = new ArrayList<>();

    public void addAppointment(Appointment appt) {
        try {
            if (appt == null) {
                throw new InvalidDataException("Appointment is null");
            }

            appointments.add(appt);
            System.out.println("Appointment added successfully");

        } catch (InvalidDataException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void showAllAppointments() {
        for (Appointment a : appointments) {
            a.showAppointment();
            System.out.println("-------------------");
        }
    }
}