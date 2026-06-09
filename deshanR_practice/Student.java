package deshanR_practice;

public class Student {
    private int studentID;
    private String studentName;
    private String degreeProgram;
    private double semesterFee;

    public Student() {
        this.studentID = 0;
        this.studentName = "Not Assigned";
        this.degreeProgram = "Not Assigned";
        this.semesterFee = 0.0;
    }
    public Student(int studentID,String name) {
        this.studentID = studentID;
        this.studentName = name;
    }

    public Student(int studentID, String studentName, String degreeProgram, double semesterFee) {
        this.studentID = studentID;
        this.studentName = studentName;
        this.degreeProgram = degreeProgram;
        this.semesterFee = semesterFee;
    }
    public void displayStudentDetails(){
        System.out.println("Student ID: " + this.studentID);
        System.out.println("Student Name: " + this.studentName);
        System.out.println("Degree Program: " + this.degreeProgram);
    }
    public double calculateFee(double registrationCharge){
        return registrationCharge+this.semesterFee;
    }


}
