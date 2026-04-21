public class Appointment {

    private Doctor doctor;
    private Patient patient;
    private String date;

    public Appointment(Doctor doctor, Patient patient, String date) {

        if (doctor == null) {
            throw new InsufficientDoctorException("No doctor assigned!");
        }

        if (patient == null) {
            throw new InvalidDataException("Patient cannot be null");
        }

        this.doctor = doctor;
        this.patient = patient;
        this.date = date;
    }

    public void showAppointment() {
        System.out.println("Appointment on " + date);
        System.out.println("Doctor: " + doctor.getName());
        System.out.println("Patient: " + patient.getName());
    }
}