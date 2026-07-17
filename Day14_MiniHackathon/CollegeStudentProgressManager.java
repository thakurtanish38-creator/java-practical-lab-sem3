import java.util.Scanner;

class Student {
    int rollNumber;
    String name;
    int[] marks;
    int attendance;

    Student(int rollNumber, String name, int[] marks, int attendance) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.marks = marks;
        this.attendance = attendance;
    }

    int total() {
        int sum = 0;
        for (int m : marks) sum += m;
        return sum;
    }

    double average() {
        return total() / (double) marks.length;
    }

    String result() {
        return average() >= 40 ? "PASS" : "FAIL";
    }

    String attendanceStatus() {
        return attendance >= 75 ? "Satisfactory" : "Shortage";
    }
}

public class CollegeStudentProgressManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        Student[] students = new Student[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Roll number: ");
            int roll = sc.nextInt();
            sc.nextLine();
            System.out.print("Name: ");
            String name = sc.nextLine();

            int[] marks = new int[5];
            System.out.println("Enter 5 marks:");
            for (int j = 0; j < 5; j++) {
                marks[j] = sc.nextInt();
            }
            System.out.print("Attendance: ");
            int attendance = sc.nextInt();
            sc.nextLine();

            students[i] = new Student(roll, name, marks, attendance);
        }

        System.out.println("\nCLASS REPORT");
        for (Student s : students) {
            System.out.printf("%d %s - Total: %d, Average: %.2f, Result: %s, Attendance: %s%n",
                    s.rollNumber, s.name, s.total(), s.average(), s.result(), s.attendanceStatus());
        }

        sc.close();
    }
}
