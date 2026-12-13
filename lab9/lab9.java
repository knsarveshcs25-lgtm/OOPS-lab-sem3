package lab9;

import java.util.Scanner;

// 1. Enumeration representing possible exam outcomes
enum Result {
    PASS, FAIL, ABSENT
}

// 2. Student class storing details using Wrapper objects and Enum
class Student {
    private String usn;
    private String name;
    private Integer marks; // Wrapper class used instead of primitive int
    private Result resultStatus;

    // Constructor demonstrating AUTOBOXING (primitive int -> Integer object)
    public Student(String usn, String name, int rawMarks) {
        this.usn = usn;
        this.name = name;
        this.marks = rawMarks; // Autoboxing occurs automatically here
        calculateResult();
    }

    // Method demonstrating UNBOXING (Integer object -> primitive int)
    private void calculateResult() {
        // 'marks' (Integer) is automatically unboxed to 'int' for comparisons
        if (marks == -1) {
            this.resultStatus = Result.ABSENT;
        } else if (marks >= 40) {
            this.resultStatus = Result.PASS;
        } else {
            this.resultStatus = Result.FAIL;
        }
    }

    public void displayResult() {
        System.out.println("\n--- Student Exam Report ---");
        System.out.println("USN           : " + usn);
        System.out.println("Name          : " + name);
        
        // Unboxing occurs again when checking marks == -1
        if (marks == -1) {
            System.out.println("Marks         : N/A (Absent)");
        } else {
            // Integer object is unboxed/converted for display
            int finalMarks = marks; // Explicit unboxing demonstration
            System.out.println("Marks         : " + finalMarks);
        }
        
        System.out.println("Result Status : " + resultStatus);
        System.out.println("---------------------------");
    }
}

public class lab9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Student USN: ");
        String usn = scanner.nextLine();

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Marks (0-100, or -1 if Absent): ");
        int inputMarks = scanner.nextInt(); // Primitive int input

        // Passing primitive 'int' to constructor triggers Autoboxing
        Student student = new Student(usn, name, inputMarks);
        student.displayResult();

        scanner.close();
        System.out.println("\nKN Sarvesh Kumar\n1WN25CS104");
    }
}
