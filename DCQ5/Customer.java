package DCQ5;

public class Customer {
    private String customerID;
    private String customerName;
    private String contactNo;

    public Customer(String customerID, String customerName, String contactNo) {
        this.customerID = customerID;
        this.customerName = customerName;
        this.contactNo = contactNo;
    }

    public String getCustomerID() {
        return customerID;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getContactNo() {
        return contactNo;
    }

    public void setCustomerID(String customerID) {
        this.customerID = customerID;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setContactNo(String contactNo) {
        this.contactNo = contactNo;
    }
}
