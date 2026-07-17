import java.util.Scanner;

public class ElectricityConsumptionEstimator {

    static final double RATE_PER_UNIT = 6.0;

    static double calculateBill(int units) {
        return units * RATE_PER_UNIT;
    }

    static double calculateBill(int units, double equipmentCharge) {
        return (units * RATE_PER_UNIT) + equipmentCharge;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Consumer Type: Room / Laboratory");
        System.out.print("Type: ");
        String type = sc.nextLine();
        System.out.print("Units: ");
        int units = sc.nextInt();

        System.out.println("\nELECTRICITY ESTIMATE");
        System.out.println("Type: " + type);

        if (type.equalsIgnoreCase("Laboratory")) {
            System.out.print("Fixed equipment charge: ");
            double equipmentCharge = sc.nextDouble();
            double energyCharge = units * RATE_PER_UNIT;
            double total = calculateBill(units, equipmentCharge);

            System.out.printf("Energy Charge: Rs. %.2f%n", energyCharge);
            System.out.printf("Equipment Charge: Rs. %.2f%n", equipmentCharge);
            System.out.printf("Total Cost: Rs. %.2f%n", total);
        } else {
            double total = calculateBill(units);
            System.out.printf("Energy Charge: Rs. %.2f%n", total);
            System.out.printf("Total Cost: Rs. %.2f%n", total);
        }

        sc.close();
    }
}
