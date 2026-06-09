package finalmock;

public class TemperatureMonitor {
    public void checkTemperature(int temp) {
        if (temp < 100) {
            throw new InvalidTemperatureException("Temperature out of range");
        }else if (temp > 100) {
            throw new InvalidTemperatureException("Temperature out of range");
        }
    }
}
