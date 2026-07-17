import java.util.Scanner;

public class WeeklyAttendanceRecorder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] attendance = new int[7];

        System.out.println("Enter attendance for 7 days (1 = present, 0 = absent):");
        for (int i = 0; i < 7; i++) {
            int value;
            do {
                System.out.print("Day " + (i + 1) + ": ");
                value = sc.nextInt();
                if (value != 0 && value != 1) {
                    System.out.println("Invalid. Enter only 0 or 1.");
                }
            } while (value != 0 && value != 1);
            attendance[i] = value;
        }

        int presentDays = 0;
        for (int i = 0; i < attendance.length; i++) {
            if (attendance[i] == 1) presentDays++;
        }
        int absentDays = 7 - presentDays;
        double percentage = (presentDays / 7.0) * 100;

        System.out.println("\nWEEKLY ATTENDANCE");
        System.out.println("Present Days: " + presentDays);
        System.out.println("Absent Days: " + absentDays);
        System.out.printf("Attendance: %.2f%%%n", percentage);

        sc.close();
    }
}
