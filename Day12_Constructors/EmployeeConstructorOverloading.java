import java.util.Scanner;

class Employee {
    int id;
    String name;
    String department;
    double salary;

    Employee() {
        this.id = 0;
        this.name = "Not Assigned";
        this.department = "Not Assigned";
        this.salary = 0;
    }

    Employee(String name, double salary) {
        this.id = 0;
        this.name = name;
        this.department = "Not Assigned";
        this.salary = salary;
    }

    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    void display(int index) {
        if (id == 0 && department.equals("Not Assigned") && !name.equals("Not Assigned")) {
            System.out.printf("Employee %d: %s, Rs. %.2f%n", index, name, salary);
        } else if (id == 0) {
            System.out.println("Employee " + index + ": Default record created");
        } else {
            System.out.printf("Employee %d: %d, %s, %s, Rs. %.2f%n", index, id, name, department, salary);
        }
    }
}

public class EmployeeConstructorOverloading {
    public static void main(String[] args) {
        Employee e1 = new Employee();
        Employee e2 = new Employee("Amit", 45000);
        Employee e3 = new Employee(101, "Neha", "IT", 60000);

        e1.display(1);
        e2.display(2);
        e3.display(3);
    }
}
