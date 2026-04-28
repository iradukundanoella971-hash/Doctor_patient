import java.util.*;

public class Patient extends Person {

    private String id;
    private String location;
    private String phone;
    private String sex;
    private List<MedicalRecord> records = new ArrayList<>();

    public Patient(String id, String name, int age, String location, String phone, String sex) {
        super(name, age);
        this.id = id;
        this.location = location;
        this.phone = phone;
        this.sex = sex;
    }

    public void addRecord(MedicalRecord record) {
        records.add(record);
    }

    public void addRecordWithoutSave(MedicalRecord record) {
        records.add(record);
    }

    public void viewRecords() {
        if (records.isEmpty()) {
            System.out.println(" No medical records found.");
            return;
        }

        System.out.println("\nMEDICAL RECORDS FOR " + getName() + ":");
        for (MedicalRecord r : records) {
            System.out.println("   Medicine: " + r.getMedicine());
            System.out.println("  Description: " + r.getDescription());
            System.out.println("  -------------------");
        }
    }
    public String getId() { return id; }
    public String getLocation() { return location; }
    public String getPhone() { return phone; }
    public String getSex() { return sex; }
    public List<MedicalRecord> getRecords() { return records; }

    @Override
    void displayInfo() {
        System.out.println("👤 Patient: " + getName() + " | Age: " + getAge() +
                " | Location: " + location + " | Phone: " + phone);
    }
}