package deshanR_practice;
import java.util.Scanner;
public class StudentManagementApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("++++++++++++++Trainee 01 details++++++++++");
        System.out.print("Enter your registration number: ");
        int registrationNumber = scanner.nextInt();
        System.out.print("Enter your name: ");
        String name = scanner.next();
        System.out.print("enter yyour degree programme: ");
        String degree = scanner.next();
        System.out.print("Enter yor semester fee: ");
        double fee = scanner.nextDouble();
        Student S1= new Student(registrationNumber,name,degree,fee);

        System.out.println("++++++++++++++Trainee 02 details++++++++++");
        System.out.print("Enter your registration number: ");
        int registrationNumber2 = scanner.nextInt();
        System.out.print("Enter your name: ");
        String name2 = scanner.next();
        Student S2= new Student(registrationNumber2,name2);

        System.out.print("Enter dynamic Registration Charge: ");
        double registrationCharge = scanner.nextDouble();

        System.out.println("+++++++++++summary report++++++++");
        System.out.println("Student01");
        S1.displayStudentDetails();
        System.out.println("Total Cost: Rs."+S1.calculateFee(registrationCharge));

        System.out.println("Student02");
        S2.displayStudentDetails();
        System.out.println("Total Cost: Rs."+S2.calculateFee(registrationCharge));
        System.out.println("+++++++++++++++++++++++++++++++++");

    }
}