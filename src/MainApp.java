import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Hospital hospital = new Hospital();

        System.out.println("\n ............WELCOME TO HOSPITAL MANAGEMENT SYSTEM .....");

        while (true) {
            System.out.println("\n MAIN MENU");
            System.out.println("1️ Register Doctor");
            System.out.println("2️ Register Patient");
            System.out.println("3️ Book Appointment");
            System.out.println("4️ Doctor Login");
            System.out.println("5️ View All Doctors");
            System.out.println("6️ View All Patients");
            System.out.println("7️ Save All Data Manually");
            System.out.println("8️ Exit");
            System.out.print(" Choose option: ");

            int choice = input.nextInt();
            input.nextLine(); // Clear buffer

            switch (choice) {
                case 1:
                    registerDoctor(input, hospital);
                    break;

                case 2:
                    registerPatient(input, hospital);
                    break;

                case 3:
                    bookAppointment(input, hospital);
                    break;

                case 4:
                    doctorLogin(input, hospital);
                    break;

                case 5:
                    hospital.displayAllDoctors();
                    break;

                case 6:
                    hospital.displayAllPatients();
                    break;

                case 7:
                    hospital.saveAllData();
                    break;

                case 8:
                    System.out.println("\nSaving data before exit...");
                    hospital.saveAllData();
                    System.out.println(" Goodbye! Thanks for using the system.");
                    input.close();
                    return;

                default:
                    System.out.println(" Invalid choice! Please try again.");
            }
        }
    }

    private static void registerDoctor(Scanner input, Hospital hospital) {
        System.out.println("\n️ REGISTER NEW DOCTOR");

        System.out.print(" Doctor ID: ");
        String id = input.nextLine();

        System.out.print(" Name: ");
        String name = input.nextLine();

        System.out.print(" Age: ");
        int age = input.nextInt();
        input.nextLine();

        System.out.print(" Specialization (e.g., Cardiologist): ");
        String spec = input.nextLine();

        System.out.print(" Password: ");
        String pass = input.nextLine();

        Doctor doctor = new Doctor(id, name, age, spec, pass);
        hospital.registerDoctor(doctor);
    }

    private static void registerPatient(Scanner input, Hospital hospital) {
        System.out.println("\n REGISTER NEW PATIENT");

        System.out.print(" Patient ID: ");
        String id = input.nextLine();

        System.out.print("Name: ");
        String name = input.nextLine();

        System.out.print(" Age: ");
        int age = input.nextInt();
        input.nextLine();

        System.out.print(" Location: ");
        String loc = input.nextLine();

        System.out.print(" Phone: ");
        String phone = input.nextLine();

        System.out.print("Sex (M/F): ");
        String sex = input.nextLine();

        Patient patient = new Patient(id, name, age, loc, phone, sex);
        hospital.registerPatient(patient);
    }

    private static void bookAppointment(Scanner input, Hospital hospital) {
        System.out.println("\n BOOK AN APPOINTMENT");

        System.out.print("Patient Name: ");
        String patientName = input.nextLine();

        Patient patient = hospital.getPatientByName(patientName);
        if (patient == null) {
            System.out.println(" Patient not found! Please register first.");
            return;
        }

        System.out.print("️ Required Specialization: ");
        String spec = input.nextLine();

        System.out.print("Preferred Time (e.g., 10:00 AM): ");
        String time = input.nextLine();

        hospital.bookAppointment(spec, patient, time);
    }

    private static void doctorLogin(Scanner input, Hospital hospital) {
        System.out.println("\n DOCTOR LOGIN");

        System.out.print("️ Doctor Name: ");
        String name = input.nextLine();

        System.out.print(" Password: ");
        String pass = input.nextLine();

        Doctor doctor = hospital.getDoctorByName(name);

        if (doctor != null && doctor.login(name, pass)) {
            System.out.println(" Login successful! Welcome Dr. " + name);
            doctorMenu(input, doctor, hospital);
        } else {
            System.out.println(" Invalid credentials!");
        }
    }

    private static void doctorMenu(Scanner input, Doctor doctor, Hospital hospital) {
        while (true) {
            System.out.println("\n DOCTOR MENU - Dr. " + doctor.getName());
            System.out.println("1️ View My Appointments");
            System.out.println("2️ Add Medical Record");
            System.out.println("3️ View Patient Records");
            System.out.println("4️ Logout");
            System.out.print("Choose: ");

            int choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
                doctor.viewAppointments();
            }
            else if (choice == 2) {
                System.out.print("\n Patient Name: ");
                String patName = input.nextLine();
                Patient patient = hospital.getPatientByName(patName);

                if (patient != null) {
                    System.out.print("Diagnosis/Description: ");
                    String desc = input.nextLine();
                    System.out.print("Medicine Prescribed: ");
                    String med = input.nextLine();

                    MedicalRecord record = new MedicalRecord(desc, med);
                    patient.addRecord(record);
                    hospital.saveMedicalRecordToFile(patName, desc, med);
                    System.out.println("Medical record added and saved!");
                } else {
                    System.out.println("Patient not found!");
                }
            }
            else if (choice == 3) {
                System.out.print("\n...Patient Name: ");
                String patName = input.nextLine();
                Patient patient = hospital.getPatientByName(patName);

                if (patient != null) {
                    patient.viewRecords();
                } else {
                    System.out.println("Patient not found!");
                }
            }
            else if (choice == 4) {
                System.out.println("Logging out...");
                break;
            }
            else {
                System.out.println("Invalid choice!");
            }
        }
    }
}