import java.util.List;
import java.util.Scanner;

public class StudentApp {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentDAO studentDAO = new StudentDAO();

    public static void main(String[] args) {
        while (true) {
            showMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    viewStudentById();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    System.out.println("Exiting application. Goodbye! 👋");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n--- Student Management System ---");
        System.out.println("1. Add a new student");
        System.out.println("2. View all students");
        System.out.println("3. View student by ID");
        System.out.println("4. Update a student");
        System.out.println("5. Delete a student");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void addStudent() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();
        System.out.print("Enter student email: ");
        String email = scanner.nextLine();
        System.out.print("Enter student major: ");
        String major = scanner.nextLine();
        Student newStudent = new Student(name, email, major);
        studentDAO.addStudent(newStudent);
    }

    private static void viewAllStudents() {
        List<Student> students = studentDAO.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            System.out.println("\n--- All Students ---");
            for (Student student : students) {
                System.out.println(student);
            }
        }
    }

    private static void viewStudentById() {
        System.out.print("Enter student ID to view: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        Student student = studentDAO.getStudentById(id);
        if (student != null) {
            System.out.println("\n--- Student Details ---");
            System.out.println(student);
        } else {
            System.out.println("Student with ID " + id + " not found.");
        }
    }

    private static void updateStudent() {
        System.out.print("Enter student ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Student existingStudent = studentDAO.getStudentById(id);
        if (existingStudent == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter new name (current: " + existingStudent.getName() + "): ");
        String name = scanner.nextLine();
        System.out.print("Enter new email (current: " + existingStudent.getEmail() + "): ");
        String email = scanner.nextLine();
        System.out.print("Enter new major (current: " + existingStudent.getMajor() + "): ");
        String major = scanner.nextLine();

        existingStudent.setName(name);
        existingStudent.setEmail(email);
        existingStudent.setMajor(major);

        studentDAO.updateStudent(existingStudent);
    }

    private static void deleteStudent() {
        System.out.print("Enter student ID to delete: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        studentDAO.deleteStudent(id);
    }
}
