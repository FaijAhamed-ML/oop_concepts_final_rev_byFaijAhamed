package deshan_practice;

public class InvalidLectureCountException extends Exception {
    public InvalidLectureCountException() {
        super("\nError: Total lectures must be greater than zero.\n");
    }
}
