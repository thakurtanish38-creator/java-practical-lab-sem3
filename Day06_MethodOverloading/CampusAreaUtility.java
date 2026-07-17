import java.util.Scanner;

public class CampusAreaUtility {

    static double area(double side) {
        return side * side;
    }

    static double area(double length, double width) {
        return length * width;
    }

    static double area(int radius) {
        return Math.PI * radius * radius;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Shape: Square / Rectangle / Circle");
        System.out.print("Choice: ");
        String choice = sc.nextLine();

        double result;
        System.out.println("\nAREA RESULT");
        System.out.println("Shape: " + choice);

        if (choice.equalsIgnoreCase("Square")) {
            System.out.print("Side: ");
            double side = sc.nextDouble();
            result = area(side);
        } else if (choice.equalsIgnoreCase("Rectangle")) {
            System.out.print("Length: ");
            double length = sc.nextDouble();
            System.out.print("Width: ");
            double width = sc.nextDouble();
            result = area(length, width);
        } else {
            System.out.print("Radius: ");
            int radius = sc.nextInt();
            result = area(radius);
        }

        System.out.printf("Area: %.2f square units%n", result);
        sc.close();
    }
}
