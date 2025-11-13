import java.io.*;
import java.util.ArrayList;

public class FileHandler {

    public static void saveBookings(ArrayList<Booking> bookings, String filename) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (Booking booking : bookings) {
                String line = String.format("%d,%s,%s,%s,%s,%d,%.2f",
                        booking.getBookingID(),
                        booking.getGuestName(),
                        booking.getRoomType(),
                        booking.getCheckInDate(),
                        booking.getCheckOutDate(),
                        booking.getRoomNumber(),
                        booking.getTotalPrice());
                writer.write(line);
                writer.newLine();
            }
            System.out.println("Bookings saved successfully to " + filename);
        } catch (IOException e) {
            System.out.println("Error saving bookings: " + e.getMessage());
        }
    }

    public static ArrayList<Booking> loadBookings(String filename) {
        ArrayList<Booking> bookings = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 7) {
                    int id = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    String type = parts[2];
                    String checkIn = parts[3];
                    String checkOut = parts[4];
                    int roomNum = Integer.parseInt(parts[5]);
                    double totalPrice = Double.parseDouble(parts[6]);

                    Booking booking = new Booking(id, name, type, checkIn, checkOut, roomNum);
                    booking.setTotalPrice(totalPrice);
                    bookings.add(booking);
                }
            }
            System.out.println("Bookings loaded successfully from " + filename);
        } catch (FileNotFoundException e) {
            System.out.println("No existing bookings file found. Starting fresh.");
        } catch (IOException e) {
            System.out.println("Error loading bookings: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error parsing booking data: " + e.getMessage());
        }

        return bookings;
    }

    public static void saveRooms(ArrayList<Room> rooms, String filename) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (Room room : rooms) {
                String line = String.format("%d,%s,%.2f,%b",
                        room.getRoomNumber(),
                        room.getRoomType(),
                        room.getPricePerNight(),
                        room.isAvailable());
                writer.write(line);
                writer.newLine();
            }
            System.out.println("Room data saved successfully to " + filename);
        } catch (IOException e) {
            System.out.println("Error saving rooms: " + e.getMessage());
        }
    }

    public static ArrayList<Room> loadRooms(String filename) {
        ArrayList<Room> rooms = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    int roomNum = Integer.parseInt(parts[0]);
                    String type = parts[1];
                    double price = Double.parseDouble(parts[2]);
                    boolean available = Boolean.parseBoolean(parts[3]);

                    Room room = new Room(roomNum, type, price);
                    room.setAvailable(available);
                    rooms.add(room);
                }
            }
            System.out.println("Room data loaded successfully from " + filename);
        } catch (FileNotFoundException e) {
            System.out.println("No existing rooms file found. Initializing default rooms.");
        } catch (IOException e) {
            System.out.println("Error loading rooms: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error parsing room data: " + e.getMessage());
        }

        return rooms;
    }
}
