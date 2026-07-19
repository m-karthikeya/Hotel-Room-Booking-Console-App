package main;

import service.HotelService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        HotelService hotelService = new HotelService();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=====================================");
        System.out.println(" Welcome to Java Hotel Booking System");
        System.out.println("=====================================");

        while (running) {
            System.out.println("\n1. View Available Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. View All Bookings");
            System.out.println("4. Cancel a Booking");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    hotelService.displayAvailableRooms();
                    break;
                case "2":
                    hotelService.displayAvailableRooms();
                    System.out.print("\nEnter Room ID to book: ");
                    String roomId = scanner.nextLine();
                    System.out.print("Enter Guest Name: ");
                    String name = scanner.nextLine();
                    
                    int nights = 0;
                    while (nights <= 0) {
                        System.out.print("Enter number of nights: ");
                        try {
                            nights = Integer.parseInt(scanner.nextLine());
                            if (nights <= 0) System.out.println("Must be at least 1 night.");
                        } catch (NumberFormatException e) {
                            System.out.println("Please enter a valid number.");
                        }
                    }
                    
                    hotelService.bookRoom(roomId, name, nights);
                    break;
                case "3":
                    hotelService.viewBookings();
                    break;
                case "4":
                    System.out.print("Enter Booking ID to cancel: ");
                    String bId = scanner.nextLine();
                    hotelService.cancelBooking(bId);
                    break;
                case "5":
                    System.out.println("Saving data and exiting... Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        scanner.close();
    }
}