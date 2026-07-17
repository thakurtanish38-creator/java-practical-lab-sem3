import java.util.Scanner;

public class StudentGradeScholarship {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Percentage: ");
        double percentage = sc.nextDouble();
        System.out.print("Attendance: ");
        double attendance = sc.nextDouble();

        if (percentage < 0 || percentage > 100 || attendance < 0 || attendance > 100) {
            System.out.println("Validation: Invalid input (out of range 0-100)");
        } else {
            String grade;
            if (percentage >= 90) grade = "A+";
            else if (percentage >= 75) grade = "A";
            else if (percentage >= 60) grade = "B";
            else if (percentage >= 40) grade = "C";
            else grade = "F";

            boolean scholarship = (percentage >= 85 && attendance >= 90);

            System.out.println("\nACADEMIC DECISION");
            System.out.println("Grade: " + grade);
            System.out.println("Scholarship: " + (scholarship ? "Eligible" : "Not Eligible"));
            System.out.println("Validation: Input accepted");
        }

        sc.close();
    }
}
