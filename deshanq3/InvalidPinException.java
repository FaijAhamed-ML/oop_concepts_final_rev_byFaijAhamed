package deshanq3;

public class InvalidPinException extends RuntimeException {
    public InvalidPinException() {

      super("Error: PIN code must be at least 4 characters long.");
    }
}
