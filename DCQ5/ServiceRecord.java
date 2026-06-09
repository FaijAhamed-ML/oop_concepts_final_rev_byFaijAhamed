package DCQ5;

public class ServiceRecord {
    private String serviceID;
    private String serviceType;
    private double serviceCharge;

    private Customer customer; /*  the class
    should maintain access to the details of the customer who requested the service  */

    public ServiceRecord() {
        this.serviceID = "";
        this.serviceType = " ";
        this.serviceCharge = 0.0;
    }
    public ServiceRecord(String serviceID, String serviceType, double serviceCharge, Customer customer) {
        this.serviceID = serviceID;
        this.serviceType = serviceType;
        this.serviceCharge = serviceCharge;
        this.customer = customer;
    }
    public String getServiceID() {
        return serviceID;
    }
    public void setServiceID(String serviceID) {
        this.serviceID = serviceID;
    }
    public String getServiceType() {
        return serviceType;
    }
    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
    public double getServiceCharge() {
        return serviceCharge;
    }
    public Customer getCustomer() {
        return customer;
    }
    public double CalculateFinalCharge() {
        if (this.serviceCharge>10000.0){
            return serviceCharge+1500.0;
        }else {
            return serviceCharge;
        }
    }

}
