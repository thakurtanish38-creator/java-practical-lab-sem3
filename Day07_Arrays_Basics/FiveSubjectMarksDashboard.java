import java.util.Scanner;

public class FiveSubjectMarksDashboard {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] marks = new int[5];
        final int PASS_MARK = 35;

        System.out.println("Enter marks for 5 subjects (0-100):");
        for (int i = 0; i < 5; i++) {
            System.out.print("Subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
        }

        int total = 0, passed = 0, failed = 0;
        for (int i = 0; i < marks.length; i++) {
            total += marks[i];
            if (marks[i] >= PASS_MARK) passed++;
            else failed++;
        }
        double average = total / 5.0;

        System.out.println("\nMARKS DASHBOARD");
        System.out.println("Total: " + total);
        System.out.printf("Average: %.2f%n", average);
        System.out.println("Passed Subjects: " + passed);
        System.out.println("Failed Subjects: " + failed);

        sc.close();
    }
}
