public class Room {
    private int roomNumber;
    private String roomType;
    private double pricePerNight;
    private boolean isAvailable;

    public Room(int number, String type, double price) {
        this.roomNumber = number;
        this.roomType = type;
        this.pricePerNight = price;
        this.isAvailable = true;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean status) {
        this.isAvailable = status;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    @Override
    public String toString() {
        return String.format("Room %d | Type: %s | Price: $%.2f/night | Status: %s",
                roomNumber, roomType, pricePerNight,
                isAvailable ? "Available" : "Occupied");
    }
}
