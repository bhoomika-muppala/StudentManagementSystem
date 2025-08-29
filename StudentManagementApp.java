

import java.util.List;
import java.util.Scanner;

public class StudentManagementApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();
        int choice;

        do {
            System.out.println("\n----- Student Information System -----");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    sc.nextLine(); // clear buffer
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    Student student = new Student(0, name, email, age);
                    if (dao.addStudent(student)) {
                        System.out.println("Student added successfully!");
                    } else {
                        System.out.println("Failed to add student.");
                    }
                }
                case 2 -> {
                    List<Student> list = dao.getAllStudents();
                    list.forEach(System.out::println);
                }
                case 3 -> {
                    System.out.print("Enter ID to update: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter New Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter New Email: ");
                    String email = sc.nextLine();
                    System.out.print("Enter New Age: ");
                    int age = sc.nextInt();
                    Student s = new Student(id, name, email, age);
                    if (dao.updateStudent(s)) {
                        System.out.println("Student updated.");
                    } else {
                        System.out.println("Update failed.");
                    }
                }
                case 4 -> {
                    System.out.print("Enter ID to delete: ");
                    int id = sc.nextInt();
                    if (dao.deleteStudent(id)) {
                        System.out.println("Student deleted.");
                    } else {
                        System.out.println("Deletion failed.");
                    }
                }
                case 5 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}
