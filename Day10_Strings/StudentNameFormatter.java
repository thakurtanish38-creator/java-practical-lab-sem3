import java.util.Scanner;

public class StudentNameFormatter {

    static String capitalize(String name) {
        name = name.trim().toLowerCase();
        return name.substring(0, 1).toUpperCase() + name.substring(1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("First name: ");
        String first = capitalize(sc.nextLine());
        System.out.print("Middle name: ");
        String middle = capitalize(sc.nextLine());
        System.out.print("Last name: ");
        String last = capitalize(sc.nextLine());

        String fullName = first + " " + middle + " " + last;
        String initials = first.charAt(0) + ". " + middle.charAt(0) + ". " + last;

        System.out.println("\nFormatted Name: " + fullName);
        System.out.println("Initial Format: " + initials);

        sc.close();
    }
}
