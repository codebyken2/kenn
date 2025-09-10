import java.util.Scanner;

class StudentInfo {
    String name;
    String studentNumber;
    String course;

    StudentInfo(String name, String studentNumber, String course) {
        this.name = name;
        this.studentNumber = studentNumber;
        this.course = course;
    }

    void displayInfo() {
        System.out.println("Student Information");
        System.out.println("Name           : " + name);
        System.out.println("Student Number : " + studentNumber);
        System.out.println("Course         : " + course);
    }

    boolean isStudentNumberValid() {
        return studentNumber.matches("\\d{5}");
    }

    boolean isBSITCourse() {
        return course.toUpperCase().startsWith("BSIT");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Student Number: ");
        String studNum = sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        StudentInfo student = new StudentInfo(name, studNum, course);

        student.displayInfo();

        if (student.isStudentNumberValid()) {
            System.out.println("Student number is valid.");
        } else {
            System.out.println("Invalid student number. Must be 8 digits.");
        }

        if (student.isBSITCourse()) {
            System.out.println("Course is valid (BSIT).");
        } else {
            System.out.println("Course must start with 'BSIT'.");
        }

        sc.close();
    }
}