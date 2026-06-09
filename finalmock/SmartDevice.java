package finalmock;

public class SmartDevice {
    private String deviceId;
    private String deviceName;
    private boolean status;

    public SmartDevice() {
        this.deviceId = "";
        this.deviceName = "";
        this.status = false;
    }

    public SmartDevice(String deviceId, String deviceName, boolean status) {
        this.deviceId = deviceId;
        this.deviceName = deviceName;
        this.status = status;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public boolean getStatus() {
        return status;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
    public void displayStatus() {
        System.out.println("Device Id: " + this.deviceId);
        System.out.println("Device Name: " + this.deviceName);
        System.out.println("Status: " + this.status);
    }
    public  void displayStatus(boolean verbose) {
        displayStatus();
        if (verbose && this.status) {
            System.out.println("Device is currently consuming the power.");
        }
    }
}

/*

You are building a system for a smart home device company.

Create a Java class named 'SmartDevice'.
1. Include private attributes: 'deviceId' (String), 'deviceName' (String), and 'status' (boolean - true for ON, false for OFF).
2. Write a default constructor that sets status to false.
3. Write an overloaded constructor that takes all three attributes as parameters.
4. Include standard Getters and Setters for all attributes.
5. Implement a method 'displayStatus()' that prints the device details.
6. Implement an overloaded method 'displayStatus(boolean verbose)' that prints the details, and if verbose is true, also prints "Device is currently consuming power" if the status is ON.

 */