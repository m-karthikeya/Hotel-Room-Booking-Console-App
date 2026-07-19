package service;

import model.Booking;
import model.Guest;
import model.Room;
import util.FileManager;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class HotelService {
    private List<Room> rooms;
    private List<Booking> bookings;

    public HotelService() {
        rooms = new ArrayList<>();
        bookings = new ArrayList<>();
        initializeRooms();
    }

    private void initializeRooms() {
        rooms.add(new Room("101", "Single", 1500.0));
        rooms.add(new Room("102", "Single", 1500.0));
        rooms.add(new Room("201", "Double", 2500.0));
        rooms.add(new Room("202", "Double", 2500.0));
        rooms.add(new Room("301", "Suite", 5000.0));
    }

    public void displayAvailableRooms() {
        System.out.println("\n--- Available Rooms ---");
        boolean found = false;
        for (Room r : rooms) {
            if (r.isAvailable()) {
                System.out.println(r);
                found = true;
            }
        }
        if (!found) System.out.println("No rooms currently available.");
    }

    public void bookRoom(String roomId, String guestName, int nights) {
        Room selectedRoom = null;
        for (Room r : rooms) {
            if (r.getRoomId().equals(roomId) && r.isAvailable()) {
                selectedRoom = r;
                break;
            }
        }

        if (selectedRoom == null) {
            System.out.println("Error: Room not found or already booked.");
            return;
        }

        Guest guest = new Guest(guestName);
        String bookingId = "BKG-" + UUID.randomUUID().toString().substring(0, 5).toUpperCase();
        Booking booking = new Booking(bookingId, guest, selectedRoom, nights);
        
        selectedRoom.setAvailable(false);
        bookings.add(booking);
        FileManager.saveBookings(bookings);

        printInvoice(booking); // Generates the cool console report
    }
    
    // THE NEW CONSOLE IDENTIFICATION REPORT
    private void printInvoice(Booking b) {
        System.out.println("\n✅ Booking Successful!");
        System.out.println("========================================");
        System.out.println("          HOTEL BOOKING INVOICE         ");
        System.out.println("========================================");
        System.out.printf( " Booking ID   : %s\n", b.getBookingId());
        System.out.printf( " Guest Name   : %s\n", b.getGuest().getName());
        System.out.printf( " Room Details : %s (%s)\n", b.getRoom().getRoomId(), b.getRoom().getType());
        System.out.printf( " Duration     : %d Night(s)\n", b.getNights());
        System.out.println("----------------------------------------");
        System.out.printf( " TOTAL PAID   : Rs. %.2f\n", b.getTotalAmount());
        System.out.println("========================================\n");
    }

    public void viewBookings() {
        System.out.println("\n--- Current Bookings ---");
        if (bookings.isEmpty()) {
            System.out.println("No active bookings.");
            return;
        }
        for (Booking b : bookings) {
            System.out.println(b);
        }
    }

    public void cancelBooking(String bookingId) {
        Booking bookingToCancel = null;
        for (Booking b : bookings) {
            if (b.getBookingId().equalsIgnoreCase(bookingId)) {
                bookingToCancel = b;
                break;
            }
        }

        if (bookingToCancel != null) {
            bookingToCancel.getRoom().setAvailable(true);
            bookings.remove(bookingToCancel);
            FileManager.saveBookings(bookings);
            System.out.println("\n✅ Booking cancelled successfully. Room is now available.");
        } else {
            System.out.println("Error: Booking ID not found.");
        }
    }
}