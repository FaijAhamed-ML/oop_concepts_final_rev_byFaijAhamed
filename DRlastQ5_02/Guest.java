package DRlastQ5_02;

public class Guest {
    private String guestID;
    private String guestName;
    private int stayDays;

    public Guest(String guestID, String guestName, int stayDays) {
        this.guestID = guestID;
        this.guestName = guestName;
        this.stayDays = stayDays;
    }

    public String getGuestID() {
        return guestID;
    }

    public String getGuestName() {
        return guestName;
    }

    public int getStayDays() {
        return stayDays;
    }

    public void setGuestID(String guestID) {
        this.guestID = guestID;
    }

    public void setGuestName(String guestName) {
        this.guestName = guestName;
    }

    public void setStayDays(int stayDays) {
        if (stayDays>0) {
            this.stayDays = stayDays;
        }else {
            System.out.println("Invalid Stay Duration! Defaulting to 1 Day");
            this.stayDays = 1;
        }
    }
    public void displayGuestDetails() {
        System.out.println("Guest ID: " + guestID);
        System.out.println("Guest Name: " + guestName);
        System.out.println("Stay Days: " + stayDays);
    }



}
