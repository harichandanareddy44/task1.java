import java.util.Scanner;

public class HotelBookingSystem {

    // Room class
    static class Room {
        int roomNumber;
        boolean booked;
        String customerName;

        Room(int roomNumber) {
            this.roomNumber = roomNumber;
            this.booked = false;
            this.customerName = "";
        }
    }

    static Scanner sc = new Scanner(System.in);

    static Room[] rooms = {
            new Room(101),
            new Room(102),
            new Room(103),
            new Room(104),
            new Room(105)
    };

    // Book Room
    static void bookRoom() {

        System.out.print("Enter Customer Name: ");
        sc.nextLine(); // Clear buffer
        String name = sc.nextLine();

        if (name.trim().isEmpty()) {
            System.out.println("Customer name cannot be empty!");
            return;
        }

        System.out.print("Enter Room Number: ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid room number!");
            sc.next();
            return;
        }

        int roomNo = sc.nextInt();

        for (Room room : rooms) {

            if (room.roomNumber == roomNo) {

                if (room.booked) {
                    System.out.println("Room is already booked.");
                } else {
                    room.booked = true;
                    room.customerName = name;
                    System.out.println("Room booked successfully!");
                }
                return;
            }
        }

        System.out.println("Room not found.");
    }

    // Cancel Booking
    static void cancelBooking() {

        System.out.print("Enter Room Number to Cancel: ");

        if (!sc.hasNextInt()) {
            System.out.println("Invalid room number!");
            sc.next();
            return;
        }

        int roomNo = sc.nextInt();

        for (Room room : rooms) {

            if (room.roomNumber == roomNo) {

                if (!room.booked) {
                    System.out.println("Room is already available.");
                } else {
                    room.booked = false;
                    room.customerName = "";
                    System.out.println("Booking cancelled successfully!");
                }
                return;
            }
        }

        System.out.println("Room not found.");
    }

    // View Available Rooms
    static void viewAvailableRooms() {

        System.out.println("\nAvailable Rooms:");

        boolean available = false;

        for (Room room : rooms) {

            if (!room.booked) {
                System.out.println("Room " + room.roomNumber);
                available = true;
            }
        }

        if (!available) {
            System.out.println("No rooms available.");
        }
    }

    // View All Rooms
    static void viewAllRooms() {

        System.out.println("\n------------------------------------------");
        System.out.printf("%-10s %-12s %-15s\n",
                "Room No", "Status", "Customer");
        System.out.println("------------------------------------------");

        for (Room room : rooms) {

            String status = room.booked ? "Booked" : "Available";
            String customer = room.booked ? room.customerName : "-";

            System.out.printf("%-10d %-12s %-15s\n",
                    room.roomNumber,
                    status,
                    customer);
        }

        System.out.println("------------------------------------------");
    }

    // Main Method
    public static void main(String[] args) {

        while (true) {

            System.out.println("\n======================================");
            System.out.println(" HOTEL BOOKING MANAGEMENT SYSTEM");
            System.out.println("======================================");
            System.out.println("1. Book Room");
            System.out.println("2. Cancel Booking");
            System.out.println("3. View Available Rooms");
            System.out.println("4. View All Rooms");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                sc.next();
                continue;
            }

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    bookRoom();
                    break;

                case 2:
                    cancelBooking();
                    break;

                case 3:
                    viewAvailableRooms();
                    break;

                case 4:
                    viewAllRooms();
                    break;

                case 5:
                    System.out.println("Thank you for using Hotel Booking System!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}