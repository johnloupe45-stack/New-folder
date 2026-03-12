import java.util.Scanner;

public class StudentApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Prompt the user for input
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Course: ");
        String course = scanner.nextLine();

        // 2. Instantiate a StudentRecord object using provided data
        StudentRecord student = new StudentRecord(id, name, course);

        // 3. Call the displayInfo method
        student.displayInfo();

        scanner.close(); // Good practice to close the scanner
    }
}