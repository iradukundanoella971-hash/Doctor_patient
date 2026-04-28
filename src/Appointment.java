public class Appointment {
    private Doctor doctor;
    private Patient patient;
    private String time;

    public Appointment(Doctor doctor, Patient patient, String time) {
        this.doctor = doctor;
        this.patient = patient;
        this.time = time;
    }

    public String getTime() { return time; }
    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }

    public void showAppointment() {
        System.out.println(" Time: " + time);
        System.out.println(" Doctor: " + doctor.getName());
        System.out.println(" Patient: " + patient.getName());
    }
}