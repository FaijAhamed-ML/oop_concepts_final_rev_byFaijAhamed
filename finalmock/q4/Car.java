package finalmock.q4;

public class Car extends Vehicle{
    private Engine engine;
    private Driver driver;
    public Car(String engineType,Driver driver){
        this.engine = new Engine(engineType);
        this.driver = driver;
    }
}
