import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ValidationHelper {

    public static boolean validateDate(String date) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        dateFormat.setLenient(false);

        try {
            Date parsedDate = dateFormat.parse(date);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }

    public static boolean validateDateRange(String checkIn, String checkOut) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        dateFormat.setLenient(false);

        try {
            Date checkInDate = dateFormat.parse(checkIn);
            Date checkOutDate = dateFormat.parse(checkOut);

            if (checkOutDate.before(checkInDate) || checkOutDate.equals(checkInDate)) {
                System.out.println("Error: Check-out date must be after check-in date.");
                return false;
            }

            Date today = new Date();
            if (checkInDate.before(today)) {
                System.out.println("Error: Check-in date cannot be in the past.");
                return false;
            }

            return true;
        } catch (ParseException e) {
            return false;
        }
    }

    public static int calculateNights(String checkIn, String checkOut) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

        try {
            Date checkInDate = dateFormat.parse(checkIn);
            Date checkOutDate = dateFormat.parse(checkOut);

            long difference = checkOutDate.getTime() - checkInDate.getTime();
            return (int) (difference / (1000 * 60 * 60 * 24));
        } catch (ParseException e) {
            return 0;
        }
    }

    public static boolean validateBookingData(Booking booking) {
        if (booking.getGuestName() == null || booking.getGuestName().trim().isEmpty()) {
            System.out.println("Error: Guest name cannot be empty.");
            return false;
        }

        if (!validateDate(booking.getCheckInDate())) {
            System.out.println("Error: Invalid check-in date format. Use yyyy-MM-dd.");
            return false;
        }

        if (!validateDate(booking.getCheckOutDate())) {
            System.out.println("Error: Invalid check-out date format. Use yyyy-MM-dd.");
            return false;
        }

        if (!validateDateRange(booking.getCheckInDate(), booking.getCheckOutDate())) {
            return false;
        }

        return true;
    }

    public static boolean validateRoomNumber(int roomNum) {
        return roomNum > 0;
    }

    public static void handleException(Exception e) {
        System.out.println("An error occurred: " + e.getMessage());
        e.printStackTrace();
    }
}
