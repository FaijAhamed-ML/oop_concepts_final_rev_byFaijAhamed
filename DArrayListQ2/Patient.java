package DArrayListQ2;

public class Patient {
    private String PatientId;
    private String name;
    private int age;

    public Patient(String patientId, String name, int age) {
        PatientId = patientId;
        this.name = name;
        this.age = age;
    }

    public void displayDetails() {
        System.out.println("Patient ID: " + PatientId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public String getPatientId() {
        return PatientId;
    }

}
