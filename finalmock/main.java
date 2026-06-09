package finalmock;

public class main {
    public static void main(String[] args) {

        TemperatureMonitor temp = new TemperatureMonitor();

        try {
            System.out.println("Initializing temperature checker...");
            temp.checkTemperature(150);
        } catch (InvalidTemperatureException e) {
            System.out.println("Exception caught: " + e.getMessage());
        } finally {
            System.out.println("Finished temperature checker.");
        }
    }
}

/*
Write a Java program that demonstrates exception handling.

1. Create a custom exception class named 'InvalidTemperatureException' that extends Exception.
2. Create a class 'TemperatureMonitor' with a method 'checkTemperature(int temp)'.
3. The method should throw an 'InvalidTemperatureException' if the temperature goes above 100 or below 0.
4. Create a main method that tests this by calling 'checkTemperature(150)', utilizing a try-catch-finally block to handle the exception and print a final cleanup message.
 */