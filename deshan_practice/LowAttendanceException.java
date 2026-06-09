package deshan_practice;

public class LowAttendanceException extends Exception {
    public LowAttendanceException() {
        super("\nError: Attendance percentage must be at least 75%.");
    }
}