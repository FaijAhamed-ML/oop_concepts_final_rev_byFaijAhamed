package deshanq3;

public class InvalidSecurityCodeException extends Exception {
    public InvalidSecurityCodeException() {

        super("Invalid Security Code! Security Code does not match.");
    }
}
