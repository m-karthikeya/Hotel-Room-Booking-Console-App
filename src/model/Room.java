package model;

public class Room {
    private String roomId;
    private String type;
    private double pricePerNight;
    private boolean isAvailable;

    public Room(String roomId, String type, double pricePerNight) {
        this.roomId = roomId;
        this.type = type;
        this.pricePerNight = pricePerNight;
        this.isAvailable = true;
    }

    public String getRoomId() { return roomId; }
    public String getType() { return type; }
    public double getPricePerNight() { return pricePerNight; }
    public boolean isAvailable() { return isAvailable; }

    public void setAvailable(boolean available) { isAvailable = available; }

    @Override
    public String toString() {
        return String.format("Room ID: %s | Type: %-8s | Price: Rs. %.2f/night", roomId, type, pricePerNight);
    }
}