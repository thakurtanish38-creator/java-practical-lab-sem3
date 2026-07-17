import java.util.Scanner;

class Vehicle {
    String vehicleNumber;
    int type; // 1 = Two-wheeler, 2 = Car

    Vehicle(String vehicleNumber, int type) {
        this.vehicleNumber = vehicleNumber;
        this.type = type;
    }

    String typeName() {
        return type == 1 ? "Two-wheeler" : "Car";
    }
}

class ParkingTicket {
    Vehicle vehicle;
    int hours;

    ParkingTicket(Vehicle vehicle, int hours) {
        this.vehicle = vehicle;
        this.hours = hours;
    }

    int calculateFee() {
        int firstHourRate = (vehicle.type == 1) ? 10 : 20;
        int extraHourRate = (vehicle.type == 1) ? 5 : 10;
        int fee = firstHourRate;
        if (hours > 1) {
            fee += (hours - 1) * extraHourRate;
        }
        return fee;
    }
}

public class UniversityParkingTicketSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of vehicles: ");
        int n = sc.nextInt();
        sc.nextLine();

        ParkingTicket[] tickets = new ParkingTicket[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Vehicle number: ");
            String number = sc.nextLine();
            System.out.print("Type (1=Two-wheeler, 2=Car): ");
            int type = sc.nextInt();
            System.out.print("Hours: ");
            int hours = sc.nextInt();
            sc.nextLine();

            tickets[i] = new ParkingTicket(new Vehicle(number, type), hours);
        }

        System.out.println();
        int totalRevenue = 0;
        for (int i = 0; i < tickets.length; i++) {
            int fee = tickets[i].calculateFee();
            totalRevenue += fee;
            System.out.println("TICKET " + (i + 1) + ": " + tickets[i].vehicle.vehicleNumber
                    + ", " + tickets[i].vehicle.typeName() + ", " + tickets[i].hours
                    + " hours, Fee Rs. " + fee);
        }
        System.out.println("Total Revenue: Rs. " + totalRevenue);

        sc.close();
    }
}
