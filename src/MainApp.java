public class MainApp {

    public static void main(String[] args) {

        try {
            Hospital hospital = new Hospital();

            Doctor d1 = new Doctor("Dr. John", 45, "Cardiology");
            Doctor d2 = new Doctor("Dr. Sarah", 38, "General");

            Patient p1 = new Patient("Alice", 25, "Heart Problem");
            Patient p2 = new Patient("Bob", 30, "Flu");

            // Add to hospital
            hospital.addDoctor(d1);
            hospital.addDoctor(d2);

            hospital.addPatient(p1);
            hospital.addPatient(p2);

            // Doctor treats patients (List)
            d1.addPatient(p1);
            d2.addPatient(p2);

            // Create appointments
            Appointment ap1 = new Appointment(d1, p1, "22 April");
            Appointment ap2 = new Appointment(d2, p2, "23 April");

            hospital.addAppointment(ap1);
            hospital.addAppointment(ap2);

            // Display
            hospital.showAppointments();

            d1.showPatients();

            // Map usage
            Doctor found = hospital.findDoctor("Dr. John");
            if (found != null) {
                System.out.println("Found doctor: " + found.getName());
            }

            // Remove example
            hospital.removeAppointment(ap1);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}