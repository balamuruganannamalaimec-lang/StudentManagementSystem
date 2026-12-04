
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        StudentManager manager = new StudentManager();

        // Load previously saved student records
        manager.setAllStudents(FileHandler.loadStudents());

        int choice;

        System.out.println("=================================");
        System.out.println("   STUDENT MANAGEMENT SYSTEM");
        System.out.println("=================================");

        while (true) {

            System.out.println("\n1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Save and Exit");

            System.out.print("\nEnter your choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = Integer.parseInt(scanner.nextLine());

                    System.out.print("Enter Student Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Student Age: ");
                    int age = Integer.parseInt(scanner.nextLine());

                    Student student = new Student(id, name, age);

                    manager.addStudent(student);
                    FileHandler.saveStudents(manager.getAllStudents());
                    break;

                case 2:
                    manager.viewStudents();
                    break;

                case 3:
                    System.out.print("Enter Student ID to search: ");
                    int searchId = Integer.parseInt(scanner.nextLine());

                    Student found = manager.searchStudent(searchId);

                    if (found != null) {
                        found.displayStudent();
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Student ID to update: ");
                    int updateId = Integer.parseInt(scanner.nextLine());

                    System.out.print("Enter New Name: ");
                    String newName = scanner.nextLine();

                    System.out.print("Enter New Age: ");
                    int newAge = Integer.parseInt(scanner.nextLine());

                    manager.updateStudent(updateId, newName, newAge);
                    FileHandler.saveStudents(manager.getAllStudents());
                    break;

                case 5:
                    System.out.print("Enter Student ID to delete: ");
                    int deleteId = Integer.parseInt(scanner.nextLine());

                    manager.deleteStudent(deleteId);
                    FileHandler.saveStudents(manager.getAllStudents());
                    break;

                case 6:
                    FileHandler.saveStudents(manager.getAllStudents());

                    System.out.println("Exiting Student Management System.");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
