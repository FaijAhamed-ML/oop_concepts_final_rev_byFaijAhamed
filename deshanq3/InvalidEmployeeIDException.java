package deshanq3;

public class InvalidEmployeeIDException extends Exception {
    public InvalidEmployeeIDException() {
        super("Invalid Employee ID! Employee ID does not match.");
    }
}
