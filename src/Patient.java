public class Patient extends Person {

    private String illness;

    public Patient(String name, int age, String illness) {
        super(name, age);
        this.illness = illness;
    }

    @Override
    void displayInfo() {
        System.out.println("Patient: " + getName() +
                ", Age: " + getAge() +
                ", Illness: " + illness);
    }
}