import java.util.Scanner;

public class ParkingFeeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Vehicle Types: 1 = Two-wheeler, 2 = Car");
        System.out.print("Vehicle type: ");
        int vehicleType = sc.nextInt();
        System.out.print("Parking hours: ");
        int hours = sc.nextInt();

        if (hours < 1 || hours > 12) {
            System.out.println("Invalid hours. Must be between 1 and 12.");
        } else {
            String vehicleName;
            int firstHourRate, extraHourRate;

            switch (vehicleType) {
                case 1:
                    vehicleName = "Two-wheeler";
                    firstHourRate = 10;
                    extraHourRate = 5;
                    break;
                case 2:
                    vehicleName = "Car";
                    firstHourRate = 20;
                    extraHourRate = 10;
                    break;
                default:
                    vehicleName = "Unknown";
                    firstHourRate = 0;
                    extraHourRate = 0;
            }

            int fee = firstHourRate;
            if (hours > 1) {
                fee += (hours - 1) * extraHourRate;
            }

            System.out.println("\nPARKING FEE");
            System.out.println("Vehicle: " + vehicleName);
            System.out.println("Hours: " + hours);
            System.out.println("Fee: Rs. " + fee);
        }

        sc.close();
    }
}
