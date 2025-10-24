import java.util.*;

// Class to represent a Student
class Student {
    int rollNo;
    String name;
    int age;
    String grade;

    // Constructor
    Student(int rollNo, String name, int age, String grade) {
        this.rollNo = rollNo;
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    // Display student details
    void display() {
        System.out.println("Roll No: " + rollNo + " | Name: " + name + " | Age: " + age + " | Grade: " + grade);
    }
}

public class StudentManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        int choice = 0;

        do {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            // Check for valid input
            while (!sc.hasNextInt()) {
                System.out.print("⚠ Please enter a valid number: ");
                sc.next();
            }
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Roll No: ");
                    while (!sc.hasNextInt()) {
                        System.out.print("⚠ Please enter a valid Roll No: ");
                        sc.next();
                    }
                    int roll = sc.nextInt();
                    sc.nextLine(); // consume newline

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    while (!sc.hasNextInt()) {
                        System.out.print("⚠ Please enter a valid Age: ");
                        sc.next();
                    }
                    int age = sc.nextInt();
                    sc.nextLine(); // consume newline

                    System.out.print("Enter Grade: ");
                    String grade = sc.nextLine();

                    students.add(new Student(roll, name, age, grade));
                    System.out.println("✅ Student added successfully!");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No students found!");
                    } else {
                        System.out.println("\n--- Student List ---");
                        for (Student s : students) {
                            s.display();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Roll No to search: ");
                    while (!sc.hasNextInt()) {
                        System.out.print("⚠ Please enter a valid Roll No: ");
                        sc.next();
                    }
                    int searchRoll = sc.nextInt();
                    boolean found = false;

                    for (Student s : students) {
                        if (s.rollNo == searchRoll) {
                            s.display();
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("❌ Student not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Roll No to delete: ");
                    while (!sc.hasNextInt()) {
                        System.out.print("⚠ Please enter a valid Roll No: ");
                        sc.next();
                    }
                    int deleteRoll = sc.nextInt();
                    boolean removed = students.removeIf(s -> s.rollNo == deleteRoll);
                    if (removed) {
                        System.out.println("🗑 Student deleted successfully!");
                    } else {
                        System.out.println("❌ Student not found!");
                    }
                    break;

                case 5:
                    System.out.println("👋 Exiting program... Thank you!");
                    break;

                default:
                    System.out.println("⚠ Invalid choice! Try again.");
            }
        } while (choice != 5);

        sc.close();
    }
}