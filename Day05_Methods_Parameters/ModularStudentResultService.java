import java.util.Scanner;

public class ModularStudentResultService {

    static int calculateTotal(int m1, int m2, int m3, int m4, int m5) {
        return m1 + m2 + m3 + m4 + m5;
    }

    static double calculatePercentage(int total, int maxMarks) {
        return (total / (double) maxMarks) * 100;
    }

    static boolean isPassed(double percentage) {
        return percentage >= 40;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 5 marks: ");
        int m1 = sc.nextInt(), m2 = sc.nextInt(), m3 = sc.nextInt(), m4 = sc.nextInt(), m5 = sc.nextInt();

        int total = calculateTotal(m1, m2, m3, m4, m5);
        double percentage = calculatePercentage(total, 500);
        boolean passed = isPassed(percentage);

        System.out.println("\nSTUDENT RESULT");
        System.out.println("Total: " + total);
        System.out.printf("Percentage: %.2f%%%n", percentage);
        System.out.println("Status: " + (passed ? "PASS" : "FAIL"));

        sc.close();
    }
}
