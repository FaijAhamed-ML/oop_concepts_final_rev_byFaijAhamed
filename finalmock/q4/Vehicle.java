package finalmock.q4;

public class Vehicle {
    public void start(){
        System.out.println("Vehicle started");
    }
}
/*
 Demonstrate your knowledge of Object Relationships by coding the following scenario in Java:

1. Create a class 'Engine'.
2. Create a class 'Driver'.
3. Create a class 'Car'.
   - A Car *is a* Vehicle (assume a basic Vehicle class exists with a start() method).
   - A Car *has a* Engine. If the Car is destroyed, the Engine is destroyed (Composition).
   - A Car *has a* Driver. The Driver can exist independently of the Car (Aggregation).
4. Implement the constructor in the 'Car' class to properly initialize both relationships.
 */