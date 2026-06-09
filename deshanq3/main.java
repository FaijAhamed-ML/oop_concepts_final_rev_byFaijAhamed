package deshanq3;
import java.util.Scanner;
public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your mail address: ");
        try {
            String mailAddress = sc.next();
            if (!mailAddress.contains("@")) {
                throw new InvalidEmailException();
            }
            System.out.print("Enter the pin code: ");
            try {
                String pinCode = sc.next();
                if (!(pinCode.length() >= 4)) {
                    throw new InvalidPinException();
                }
                    System.out.println("Login details accepted successfully.");
            }catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }
}
