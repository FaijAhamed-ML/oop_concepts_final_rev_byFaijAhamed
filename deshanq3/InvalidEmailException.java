package deshanq3;

public class InvalidEmailException extends RuntimeException {
    public InvalidEmailException() {
        super("Error: Invalid email address. Email must contain '@'.");
    }
}
