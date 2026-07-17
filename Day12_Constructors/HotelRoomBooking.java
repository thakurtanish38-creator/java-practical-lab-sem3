import java.util.Scanner;

class Room {
    int roomNumber;
    String roomType;
    double dailyRate;
    boolean isAvailable;

    Room(int roomNumber, String roomType, double dailyRate) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.dailyRate = dailyRate;
        this.isAvailable = true;
    }

    double bookRoom(int days) {
        if (isAvailable) {
            isAvailable = false;
            return dailyRate * days;
        }
        return -1;
    }
}

public class HotelRoomBooking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Room number: ");
        int roomNo = sc.nextInt();
        sc.nextLine();
        System.out.print("Room type: ");
        String type = sc.nextLine();
        System.out.print("Daily rate: ");
        double rate = sc.nextDouble();
        System.out.print("Stay days: ");
        int days = sc.nextInt();

        Room room = new Room(roomNo, type, rate);
        double amount = room.bookRoom(days);

        System.out.println("\nBOOKING DETAILS");
        System.out.println("Room: " + room.roomNumber + " - " + room.roomType);
        System.out.println("Days: " + days);
        System.out.printf("Total Amount: Rs. %.2f%n", amount);
        System.out.println("Status: " + (room.isAvailable ? "Available" : "Booked"));

        sc.close();
    }
}
