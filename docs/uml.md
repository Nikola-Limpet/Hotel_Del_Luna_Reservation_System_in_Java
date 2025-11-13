classDiagram
    class HotelReservationSystem {
        -ArrayList~Booking~ bookings
        -ArrayList~Room~ rooms
        -String dataFile
        +main(String[] args)
        +displayMenu()
        +bookRoom()
        +viewAvailability()
        +cancelReservation()
        +searchBooking()
        +saveToFile()
        +loadFromFile()
    }

    class Booking {
        -int bookingID
        -String guestName
        -String roomType
        -String checkInDate
        -String checkOutDate
        -double totalPrice
        -int roomNumber
        +Booking(int id, String name, String type, String checkIn, String checkOut, int roomNum)
        +calculateTotalCost(int nights, double rate) double
        +getBookingID() int
        +getGuestName() String
        +getRoomNumber() int
        +toString() String
        +setTotalPrice(double price)
    }

    class Room {
        -int roomNumber
        -String roomType
        -double pricePerNight
        -boolean isAvailable
        +Room(int number, String type, double price)
        +isAvailable() boolean
        +setAvailable(boolean status)
        +getRoomNumber() int
        +getRoomType() String
        +getPricePerNight() double
        +toString() String
    }

    class FileHandler {
        +saveBookings(ArrayList~Booking~ bookings, String filename)
        +loadBookings(String filename) ArrayList~Booking~
        +saveRooms(ArrayList~Room~ rooms, String filename)
        +loadRooms(String filename) ArrayList~Room~
    }

    class ValidationHelper {
        +validateDate(String date) boolean
        +validateBookingData(Booking booking) boolean
        +validateRoomNumber(int roomNum) boolean
        +handleException(Exception e)
    }

    HotelReservationSystem "1" --> "*" Booking : manages
    HotelReservationSystem "1" --> "*" Room : manages
    HotelReservationSystem --> FileHandler : uses
    HotelReservationSystem --> ValidationHelper : uses