package DArrayListQ2;
import java.util.ArrayList;
import java.util.Scanner;
public class Hospital {
    public static void main(String[] args) {
        ArrayList<Patient> patientList=new ArrayList<>();
        Scanner sc=new Scanner(System.in);
        while (true) {
            System.out.print("Enter Patient ID: ");
            String patientId=sc.next();
            if (patientId.equals("S")) {
                break;
            }
            System.out.print("Enter Patient Name: ");
            String patientName=sc.next();
            System.out.print("Enter Patient age: ");
            int patientAge=sc.nextInt();

            Patient p=new Patient(patientId,patientName,patientAge);
            patientList.add(p);
        }

        boolean found=false;
        System.out.println("Enter Patient ID what do u want to remove: ");
        String patientId=sc.next();
        for (Patient P:patientList){
            if (patientId.equals(P.getPatientId())){
                patientList.remove(P);
                System.out.println("Patient record removed successfully.");
                found=true;
                break;
            }
        }
        if (!found){
            System.out.println("Patient ID not found. No record removed.");
        }

        System.out.println("total number of patients currently in patientList: "+patientList.size());

        int i=0;
        for (Patient p:patientList){
            i++;
            System.out.println("patient "+i+"'s details.");
            p.displayDetails();
        }
    }


}
