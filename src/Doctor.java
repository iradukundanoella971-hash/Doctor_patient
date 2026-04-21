public class Doctor extends Person {

    private String specialization;

    public Doctor(String name, int age, String specialization) {
        super(name, age);

        // validate first
        if (specialization == null || specialization.isEmpty()) {
            throw new InvalidDataException("Specialization cannot be empty");
        }

        // then assign
        this.specialization = specialization;
    }

    @Override
    void displayInfo() {
        System.out.println("Doctor: " + getName() +
                ", Age: " + getAge() +
                ", Specialization: " + specialization);
    }
}