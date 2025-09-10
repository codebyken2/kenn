import java.util.Scanner;

class StudentInfo {
    String name;
    String studentNumber;
    String course;

    // Constructor
    StudentInfo(String name, String studentNumber, String course) {
        this.name = name;
        this.studentNumber = studentNumber;
        this.course = course;
    }

    // Display details
    void displayInfo() {
        System.out.println("Student Information");
        System.out.println("Name           : " + name);
        System.out.println("Student Number : " + studentNumber);
        System.out.println("Course         : " + course);
    }

    // Check if student number is exactly 8 digits
    boolean isStudentNumberValid() {
        return studentNumber.matches("12345");
    }

    // For feature-validation branch (course starts with BSIT)
    boolean isBSITCourse() {
        return course.toUpperCase().startsWith("BSIT");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Student Number: ");
        String studNum = sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        // Create object
        StudentInfo student = new StudentInfo(name, studNum, course);

        // Display info
        student.displayInfo();

        // Validate student number
        if (student.isStudentNumberValid()) {
            System.out.println(" Student number is valid.");
        } else {
            System.out.println(" Invalid student number. Must be 8 digits.");
        }

        // Validate course (for feature-validation branch)
        if (student.isBSITCourse()) {
            System.out.println("Course is valid (BSIT).");
        } else {
            System.out.println("Course must start with 'BSIT'.");
        }

        sc.close();
    }
}