package util;

import model.Booking;
import java.io.*;
import java.util.List;

public class FileManager {
    // Navigates one folder up from 'src', into 'data'
    private static final String DIR_PATH = "../data"; 
    private static final String FILE_PATH = DIR_PATH + "/bookings.csv";

    public static void saveBookings(List<Booking> bookings) {
        // Automatically create the data folder if it doesn't exist
        File dir = new File(DIR_PATH);
        if (!dir.exists()) {
            dir.mkdirs(); 
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_PATH))) {
            writer.println("BookingID,GuestName,RoomID,Nights,TotalAmount");
            for (Booking b : bookings) {
                writer.printf("%s,%s,%s,%d,%.2f%n",
                        b.getBookingId(),
                        b.getGuest().getName(),
                        b.getRoom().getRoomId(),
                        b.getNights(),
                        b.getTotalAmount());
            }
        } catch (IOException e) {
            System.out.println("Error saving bookings (Ensure the file isn't open elsewhere!): " + e.getMessage());
        }
    }
}