package model;

public class Booking {
    private String bookingId;
    private Guest guest;
    private Room room;
    private int nights;
    private double totalAmount;

    public Booking(String bookingId, Guest guest, Room room, int nights) {
        this.bookingId = bookingId;
        this.guest = guest;
        this.room = room;
        this.nights = nights;
        this.totalAmount = room.getPricePerNight() * nights;
    }

    public String getBookingId() { return bookingId; }
    public Guest getGuest() { return guest; }
    public Room getRoom() { return room; }
    public double getTotalAmount() { return totalAmount; }
    public int getNights() { return nights; }

    @Override
    public String toString() {
        return String.format("Booking ID: %s | Guest: %s | Room: %s | Nights: %d | Total: Rs. %.2f", 
                bookingId, guest.getName(), room.getRoomId(), nights, totalAmount);
    }
}