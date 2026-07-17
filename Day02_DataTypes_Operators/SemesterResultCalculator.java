import java.util.Scanner;

public class SemesterResultCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks in 5 subjects: ");
        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();
        int m4 = sc.nextInt();
        int m5 = sc.nextInt();

        int total = m1 + m2 + m3 + m4 + m5;
        double percentage = (total / 500.0) * 100;
        boolean pass = percentage >= 40;

        System.out.println("\nSEMESTER RESULT");
        System.out.println("Total Marks: " + total + " / 500");
        System.out.printf("Percentage: %.2f%%%n", percentage);
        System.out.println("Result: " + (pass ? "PASS" : "FAIL"));

        sc.close();
    }
}
