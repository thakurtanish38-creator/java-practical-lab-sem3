import java.util.Scanner;

class Student {
    int rollNumber;
    String name;
    int marks;
    int attendance;

    void assignData(int rollNumber, String name, int marks, int attendance) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.marks = marks;
        this.attendance = attendance;
    }

    String calculateResult() {
        return marks >= 40 ? "PASS" : "FAIL";
    }

    void displayProfile() {
        System.out.println(rollNumber + " - " + name + " - Marks: " + marks
                + " - Attendance: " + attendance + "% - " + calculateResult());
    }
}

public class StudentAcademicProfile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        Student[] students = new Student[n];
        for (int i = 0; i < n; i++) {
            students[i] = new Student();
            System.out.print("Roll number: ");
            int roll = sc.nextInt();
            sc.nextLine();
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Marks: ");
            int marks = sc.nextInt();
            System.out.print("Attendance: ");
            int attendance = sc.nextInt();
            sc.nextLine();
            students[i].assignData(roll, name, marks, attendance);
        }

        System.out.println("\nSTUDENT PROFILES");
        for (Student s : students) {
            s.displayProfile();
        }

        sc.close();
    }
}
