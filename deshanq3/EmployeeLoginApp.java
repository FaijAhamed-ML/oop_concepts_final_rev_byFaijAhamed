package deshanq3;
import java.util.Scanner;
public class EmployeeLoginApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try{
            System.out.print("Enter Employee ID: ");
            String employeeID = sc.next();
            System.out.print("Enter Security Code: ");
            String securityCode = sc.next();
            if(!employeeID.equals("EMP2025")){
                throw new InvalidEmployeeIDException();
            } else if (!securityCode.equals("SEC@123")) {
                throw new InvalidSecurityCodeException();
            }else {
                System.out.println("\nAccess Granted!");
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

    }
}
