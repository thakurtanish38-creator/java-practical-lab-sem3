import java.util.Scanner;

public class CourierChargeCalculator {

    static double calculateCharge(double weight) {
        // Local delivery: flat rate per kg
        return weight * 50;
    }

    static double calculateCharge(double weight, double distance) {
        // Outstation delivery: weight rate + distance rate
        return (weight * 50) + (distance * 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Delivery Type: 1 = Local, 2 = Outstation");
        System.out.print("Delivery type: ");
        int type = sc.nextInt();
        System.out.print("Weight (kg): ");
        double weight = sc.nextDouble();

        double charge;
        if (type == 1) {
            charge = calculateCharge(weight);
            System.out.println("\nCOURIER CHARGE");
            System.out.println("Delivery: Local");
            System.out.println("Weight: " + weight + " kg");
        } else {
            System.out.print("Distance (km): ");
            double distance = sc.nextDouble();
            charge = calculateCharge(weight, distance);
            System.out.println("\nCOURIER CHARGE");
            System.out.println("Delivery: Outstation");
            System.out.println("Weight: " + weight + " kg");
            System.out.println("Distance: " + distance + " km");
        }
        System.out.printf("Charge: Rs. %.2f%n", charge);

        sc.close();
    }
}
