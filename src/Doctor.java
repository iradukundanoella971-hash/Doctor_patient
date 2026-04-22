import java.util.ArrayList;
import java.util.List;

public class Doctor extends Person {

    private String specialization;

    // 🔥 One-to-Many: One doctor → many patients
    // Using List because a doctor can treat multiple patients
    private List<Patient> patients = new ArrayList<>();

    public Doctor(String name, int age, String specialization) {
        super(name, age);

        if (specialization == null || specialization.trim().isEmpty()) {
            throw new InvalidDataException("Specialization cannot be empty");
        }

        this.specialization = specialization;
    }

    // Add patient
    public void addPatient(Patient patient) {
        patients.add(patient);
    }

    // Show patients
    public void showPatients() {
        System.out.println("Patients treated by Dr. " + getName());
        for (Patient p : patients) {
            System.out.println("- " + p.getName());
        }
    }

    @Override
    void displayInfo() {
        System.out.println("Doctor: " + getName() +
                ", Age: " + getAge() +
                ", Specialization: " + specialization);
    }
}