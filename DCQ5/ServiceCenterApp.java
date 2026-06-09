package DCQ5;
import java.util.Scanner;
public class ServiceCenterApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Your Customer ID:");
        String customerID = input.next();
        System.out.print("Enter Your Customer Name:");
        String customerName = input.next();
        System.out.print("Enter Your Customer Contact No:");
        String customerContactNo = input.next();
        System.out.println("Enter Your Service ID:");
        String serviceID = input.next();
        System.out.println("Enter Your Service type:");
        String serviceType = input.next();
        System.out.println("Enter Your Service Charge:");
        double serviceCharge = input.nextDouble();
        Customer C1=new Customer(customerID,customerName,customerContactNo);
        ServiceRecord S1=new ServiceRecord(serviceID,serviceType,serviceCharge,C1);

        System.out.println("=============The Report=============");
        System.out.println("The serivice id is: "+S1.getServiceID());
        System.out.println("The name of the customer is: "+S1.getCustomer().getCustomerName());
        System.out.println("the service type is: "+S1.getServiceType());
        System.out.println("The service charge is: "+S1.getServiceCharge());
        System.out.println("The Original service charge is: "+S1.getServiceCharge());
        System.out.println("The Final charge is: "+S1.CalculateFinalCharge());

    }
}
