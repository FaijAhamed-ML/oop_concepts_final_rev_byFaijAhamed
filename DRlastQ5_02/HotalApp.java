package DRlastQ5_02;
import java.util.Scanner;
public class HotalApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter guest ID: ");
        String guestID = sc.next();
        System.out.print("Enter Guest Name: ");
        String guestName = sc.next();
        System.out.print("Enter Staying days: ");
        int stayDays = sc.nextInt();
        System.out.print("Enter the reservation id: ");
        String reservationID = sc.next();
        System.out.print("Enter Room Type: ");
        String roomType = sc.next();
        System.out.print("Enter Room Charge: ");
        double roomCharge = sc.nextDouble();

        Reservation R1= new Reservation(reservationID,roomType,roomCharge,guestID,guestName,stayDays);

        System.out.println("===========Report=============");
        R1.displayDetails();
        R1.displayDetails();
        System.out.println("====The final Bill====");
        System.out.println("The total bill is: "+R1.CalculateTotalBill());
    }
}
