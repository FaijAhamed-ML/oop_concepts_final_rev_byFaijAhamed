package DRlastQ5_02;

import DCQ5.Customer;

public class Reservation {
    private String reservationID;
    private Guest customer;
    private String roomType;
    private double roomCharge;

    public Reservation(String reservationID, String roomType, double roomCharge, String guestID,String guestName, int stayDays) {
        this.reservationID = reservationID;
        this.customer = new Guest(guestID,guestName, stayDays);
        this.roomType = roomType;
        this.roomCharge = roomCharge;
    }

    public String getReservationID() {
        return reservationID;
    }

    public Guest getCustomer() {
        return customer;
    }

    public String getRoomType() {
        return roomType;
    }

    public double getRoomCharge() {
        return roomCharge;
    }

    public void setReservationID(String reservationID) {
        this.reservationID = reservationID;
    }

    public void setCustomer(Guest customer) {
        this.customer = customer;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public void setRoomCharge(double roomCharge) {
        this.roomCharge = roomCharge;
    }
    public double CalculateTotalBill(){
        if (customer.getStayDays()>5){
            return roomCharge+3000.0;
        }else {
            return roomCharge;
        }
    }

    public void displayDetails(){
        customer.displayGuestDetails();
        System.out.println("reservationID: " + reservationID);
        System.out.println("Room Type: " + roomType);
        System.out.println("Room Charge: " + roomCharge);

    }
}
