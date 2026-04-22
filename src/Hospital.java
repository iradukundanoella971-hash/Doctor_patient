import java.util.*;

public class Hospital {

    // 🔥 One-to-Many: Hospital → many appointments
    // Using List because order matters and duplicates allowed
    private List<Appointment> appointments = new ArrayList<>();

    // 🔥 Unique relationship: patients must not duplicate
    // Using Set to prevent duplicate patients
    private Set<Patient> patients = new HashSet<>();

    // 🔥 Key-Value: doctor lookup
    // Using Map for fast search by name
    private Map<String, Doctor> doctors = new HashMap<>();


    // Add doctor
    public void addDoctor(Doctor doctor) {
        doctors.put(doctor.getName(), doctor);
    }

    // Add patient
    public void addPatient(Patient patient) {
        patients.add(patient);
    }

    // Create appointment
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

    // Show all appointments
    public void showAppointments() {
        for (Appointment a : appointments) {
            a.showAppointment();
            System.out.println("------------------");
        }
    }

    // Find doctor by name (Map usage)
    public Doctor findDoctor(String name) {
        return doctors.get(name);
    }

    // Remove appointment
    public void removeAppointment(Appointment appt) {
        appointments.remove(appt);
    }
}