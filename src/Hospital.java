import java.util.*;
import java.io.*;
public class Hospital {
    private Map<String, Doctor> doctors = new HashMap<>();
    private Map<String, Patient> patients = new HashMap<>();
    private static final String DOCTOR_FILE = "doctors.txt";
    private static final String PATIENT_FILE = "patients.txt";
    private static final String APPOINTMENT_FILE = "appointments.txt";
    private static final String MEDICAL_FILE = "medical_records.txt";
    public Hospital() {
        loadAllData();
    }
    public void registerDoctor(Doctor doctor) {
        if (doctors.containsKey(doctor.getName())) {
            System.out.println("Doctor already exists!");
            return;}
        doctors.put(doctor.getName(), doctor);
        saveDoctorToFile(doctor);
        System.out.println("Doctor registered and saved to doctors.txt");
    }
    public void registerPatient(Patient patient) {
        if (patients.containsKey(patient.getName())) {
            System.out.println("Patient already exists!");
            return;
        }
        patients.put(patient.getName(), patient);
        savePatientToFile(patient);
        System.out.println("Patient registered and saved to patients.txt");
    }
    public void bookAppointment(String specialization, Patient patient, String time) {
        Doctor doctor = findDoctorBySpecialization(specialization);

        if (doctor == null) {
            System.out.println(" No doctor found for: " + specialization);
            return;
        }
        if (doctor.hasAppointmentAtTime(time)) {
            System.out.println("Doctor already has an appointment at " + time);
            return;
        }

        Appointment appointment = new Appointment(doctor, patient, time);
        doctor.addAppointment(appointment);
        saveAppointmentToFile(doctor.getName(), patient.getName(), time);
        System.out.println("Appointment booked! Saved to appointments.txt");
    }

    public Doctor findDoctorBySpecialization(String spec) {
        for (Doctor d : doctors.values()) {
            if (d.getSpecialization().equalsIgnoreCase(spec)) {
                return d;
            }
        }
        return null;
    }
    public Patient getPatientByName(String name) {
        return patients.get(name);
    }

    public Doctor getDoctorByName(String name) {
        return doctors.get(name);
    }
    public void displayAllDoctors() {
        if (doctors.isEmpty()) {
            System.out.println("No doctors registered yet.");
            return;
        }

        System.out.println("\n....... ALL DOCTORS .....");
        for (Doctor d : doctors.values()) {
            System.out.println("Name: " + d.getName() + " | Specialization: " + d.getSpecialization());
        }
    }
    public void displayAllPatients() {
        if (patients.isEmpty()) {
            System.out.println("No patients registered yet.");
            return;
        }
        System.out.println("\n......ALL PATIENTS..... ");
        for (Patient p : patients.values()) {
            System.out.println("Name: " + p.getName() + " | Phone: " + p.getPhone());
        }
    }
    private void saveDoctorToFile(Doctor doctor) {
        try (FileWriter fw = new FileWriter(DOCTOR_FILE, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {

            // Format: DoctorID|Name|Age|Specialization|Password
            out.println(doctor.getDoctorId() + "|" +
                    doctor.getName() + "|" +
                    doctor.getAge() + "|" +
                    doctor.getSpecialization() + "|" +
                    doctor.getPassword());

        } catch (IOException e) {
            System.out.println("Error saving doctor: " + e.getMessage());
        }
    }

    private void savePatientToFile(Patient patient) {
        try (FileWriter fw = new FileWriter(PATIENT_FILE, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {
            out.println(patient.getId() + "|" +
                    patient.getName() + "|" +
                    patient.getAge() + "|" +
                    patient.getLocation() + "|" +
                    patient.getPhone() + "|" +
                    patient.getSex());

        } catch (IOException e) {
            System.out.println(" Error saving patient: " + e.getMessage());
        }
    }

    private void saveAppointmentToFile(String doctorName, String patientName, String time) {
        try (FileWriter fw = new FileWriter(APPOINTMENT_FILE, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {
            out.println(doctorName + "|" + patientName + "|" + time);

        } catch (IOException e) {
            System.out.println("Error saving appointment: " + e.getMessage());
        }
    }

    public void saveMedicalRecordToFile(String patientName, String description, String medicine) {
        try (FileWriter fw = new FileWriter(MEDICAL_FILE, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {

            // Format: PatientName|Description|Medicine|Date
            String date = new Date().toString();
            out.println(patientName + "|" + description + "|" + medicine + "|" + date);

        } catch (IOException e) {
            System.out.println("Error saving medical record: " + e.getMessage());
        }
    }

    private void loadAllData() {
        System.out.println("\n....LOADING DATA FROM FILES ......");
        loadDoctorsFromFile();
        loadPatientsFromFile();
        loadAppointmentsFromFile();
        loadMedicalRecordsFromFile();
        System.out.println(" ......LOADING COMPLETE ......\n");
    }

    private void loadDoctorsFromFile() {
        File file = new File(DOCTOR_FILE);
        if (!file.exists()) {
            System.out.println(" doctors.txt not found. Starting fresh.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int count = 0;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 5) {
                    String id = parts[0];
                    String name = parts[1];
                    int age = Integer.parseInt(parts[2]);
                    String spec = parts[3];
                    String password = parts[4];

                    Doctor doctor = new Doctor(id, name, age, spec, password);
                    doctors.put(name, doctor);
                    count++;
                }
            }
            System.out.println(" Loaded " + count + " doctors from doctors.txt");

        } catch (IOException e) {
            System.out.println(" Error reading doctors.txt: " + e.getMessage());
        }
    }

    private void loadPatientsFromFile() {
        File file = new File(PATIENT_FILE);
        if (!file.exists()) {
            System.out.println("⚠️ patients.txt not found. Starting fresh.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int count = 0;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 6) {
                    String id = parts[0];
                    String name = parts[1];
                    int age = Integer.parseInt(parts[2]);
                    String location = parts[3];
                    String phone = parts[4];
                    String sex = parts[5];

                    Patient patient = new Patient(id, name, age, location, phone, sex);
                    patients.put(name, patient);
                    count++;
                }
            }
            System.out.println("✅ Loaded " + count + " patients from patients.txt");

        } catch (IOException e) {
            System.out.println(" Error reading patients.txt: " + e.getMessage());
        }
    }

    private void loadAppointmentsFromFile() {
        File file = new File(APPOINTMENT_FILE);
        if (!file.exists()) {
            System.out.println("appointments.txt not found.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int count = 0;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 3) {
                    String doctorName = parts[0];
                    String patientName = parts[1];
                    String time = parts[2];

                    Doctor doctor = doctors.get(doctorName);
                    Patient patient = patients.get(patientName);

                    if (doctor != null && patient != null) {
                        Appointment appointment = new Appointment(doctor, patient, time);
                        doctor.addAppointmentWithoutSave(appointment);
                        count++;
                    }
                }
            }
            System.out.println("Loaded " + count + " appointments from appointments.txt");

        } catch (IOException e) {
            System.out.println(" Error reading appointments.txt: " + e.getMessage());
        }
    }

    private void loadMedicalRecordsFromFile() {
        File file = new File(MEDICAL_FILE);
        if (!file.exists()) {
            System.out.println("⚠medical_records.txt not found.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int count = 0;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length >= 3) {
                    String patientName = parts[0];
                    String description = parts[1];
                    String medicine = parts[2];

                    Patient patient = patients.get(patientName);
                    if (patient != null) {
                        MedicalRecord record = new MedicalRecord(description, medicine);
                        patient.addRecordWithoutSave(record);
                        count++;
                    }
                }
            }
            System.out.println("Loaded " + count + " medical records from medical_records.txt");

        } catch (IOException e) {
            System.out.println("Error reading medical_records.txt: " + e.getMessage());
        }
    }
    public void saveAllData() {
        System.out.println("\n.....SAVING ALL DATA TO FILES...");
        clearFile(DOCTOR_FILE);
        clearFile(PATIENT_FILE);
        clearFile(APPOINTMENT_FILE);
        clearFile(MEDICAL_FILE);
        for (Doctor d : doctors.values()) {
            saveDoctorToFile(d);
        }
        for (Patient p : patients.values()) {
            savePatientToFile(p);
        }
        for (Doctor d : doctors.values()) {
            for (Appointment a : d.getAppointments()) {
                saveAppointmentToFile(d.getName(), a.getPatient().getName(), a.getTime());
            }
        }
        for (Patient p : patients.values()) {
            for (MedicalRecord r : p.getRecords()) {
                saveMedicalRecordToFile(p.getName(), r.getDescription(), r.getMedicine());
            }
        }

        System.out.println("...... SAVE COMPLETE ...\n");
    }

    private void clearFile(String filename) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            // Just open and close to clear
        } catch (IOException e) {
            System.out.println("Error clearing file: " + filename);
        }
    }
}