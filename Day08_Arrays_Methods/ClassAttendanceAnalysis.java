import java.util.Scanner;

public class ClassAttendanceAnalysis {

    static void readAttendance(double[] values, Scanner sc) {
        for (int i = 0; i < values.length; i++) {
            System.out.print("Student " + (i + 1) + " attendance %: ");
            values[i] = sc.nextDouble();
        }
    }

    static double calculateAverage(double[] values) {
        double sum = 0;
        for (double v : values) sum += v;
        return sum / values.length;
    }

    static int countShortage(double[] values, double limit) {
        int count = 0;
        for (double v : values) {
            if (v < limit) count++;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of students: ");
        int n = sc.nextInt();
        double[] attendance = new double[n];

        readAttendance(attendance, sc);
        double average = calculateAverage(attendance);
        int shortage = countShortage(attendance, 75);

        System.out.println("\nCLASS ATTENDANCE");
        System.out.printf("Class Average: %.2f%%%n", average);
        System.out.println("Students Below 75%: " + shortage);

        sc.close();
    }
}
