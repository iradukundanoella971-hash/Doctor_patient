public class MainApp {

    public static void main(String[] args) {

        try {
            Doctor d1 = new Doctor("Dr. John", 45, "Cardiology");
            Patient p1 = new Patient("Alice", 25, "Heart Problem");

            Appointment ap1 = new Appointment(d1, p1, "21 April 2026");

            Hospital hospital = new Hospital();
            hospital.addAppointment(ap1);

            d1.displayInfo();
            p1.displayInfo();

            hospital.showAllAppointments();

        } catch (InvalidDataException e) {
            System.out.println("Invalid Data Error: " + e.getMessage());

        } catch (InsufficientDoctorException e) {
            System.out.println("Doctor Error: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Unexpected Error: " + e.getMessage());
        }
    }
}