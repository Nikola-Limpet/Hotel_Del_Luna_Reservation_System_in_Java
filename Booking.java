public class Booking {
    private int bookingID;
    private String guestName;
    private String roomType;
    private String checkInDate;
    private String checkOutDate;
    private double totalPrice;
    private int roomNumber;

    public Booking(int id, String name, String type, String checkIn, String checkOut, int roomNum) {
        this.bookingID = id;
        this.guestName = name;
        this.roomType = type;
        this.checkInDate = checkIn;
        this.checkOutDate = checkOut;
        this.roomNumber = roomNum;
        this.totalPrice = 0.0;
    }

    public double calculateTotalCost(int nights, double rate) {
        this.totalPrice = nights * rate;
        return this.totalPrice;
    }

    public int getBookingID() {
        return bookingID;
    }

    public String getGuestName() {
        return guestName;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public String getCheckInDate() {
        return checkInDate;
    }

    public String getCheckOutDate() {
        return checkOutDate;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double price) {
        this.totalPrice = price;
    }

    @Override
    public String toString() {
        return String.format("Booking ID: %d | Guest: %s | Room: %d (%s) | Check-in: %s | Check-out: %s | Total: $%.2f",
                bookingID, guestName, roomNumber, roomType, checkInDate, checkOutDate, totalPrice);
    }
}
