import java.util.*;

public class Doctor extends Person {

    private String doctorId;
    private String specialization;
    private String password;
    private List<Appointment> appointments = new ArrayList<>();

    public Doctor(String doctorId, String name, int age, String specialization, String password) {
        super(name, age);
        this.doctorId = doctorId;
        this.specialization = specialization;
        this.password = password;
    }

    public boolean login(String name, String password) {
        return getName().equals(name) && this.password.equals(password);
    }

    public void addAppointment(Appointment appt) {
        appointments.add(appt);
    }

    public void addAppointmentWithoutSave(Appointment appt) {
        appointments.add(appt);
    }

    public boolean hasAppointmentAtTime(String time) {
        for (Appointment a : appointments) {
            if (a.getTime().equals(time)) {
                return true;
            }
        }
        return false;
    }

    public void viewAppointments() {
        if (appointments.isEmpty()) {
            System.out.println(" No appointments scheduled.");
            return;
        }

        System.out.println("\n YOUR APPOINTMENTS:");
        for (Appointment a : appointments) {
            System.out.println("  Time: " + a.getTime() + " | Patient: " + a.getPatient().getName());
        }
    }
    public String getDoctorId() { return doctorId; }
    public String getSpecialization() { return specialization; }
    public String getPassword() { return password; }
    public List<Appointment> getAppointments() { return appointments; }

    @Override
    void displayInfo() {
        System.out.println("️ Doctor: " + getName() + " | Age: " + getAge() +
                " | Specialization: " + specialization);
    }
}