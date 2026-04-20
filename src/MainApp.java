public class MainApp {

    public static void main(String[] args) {

        Doctor d1 = new Doctor("Dr. John", 45, "Cardiology");
        Patient p1 = new Patient("Alice", 25, "Heart Problem");

        Appointment ap1 = new Appointment(d1, p1, "20 April 2026");

        Hospital hospital = new Hospital();
        hospital.addAppointment(ap1);

        d1.displayInfo();
        p1.displayInfo();

        System.out.println("\nAppointments:");
        hospital.showAllAppointments();
    }
}