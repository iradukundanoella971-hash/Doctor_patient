public class MedicalRecord {
    private String description;
    private String medicine;

    public MedicalRecord(String description, String medicine) {
        this.description = description;
        this.medicine = medicine;
    }

    public String getDescription() { return description; }
    public String getMedicine() { return medicine; }

    public void showRecord() {
        System.out.println("📝 Description: " + description);
        System.out.println("💊 Medicine: " + medicine);
    }
}