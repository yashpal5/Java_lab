/*
Design and implement a Student Result Management System that efficiently collects and manages student details along with their subject marks. The system should compute the average marks for each student and determine the result status (Pass/Fail) based on the calculated average. 
The application must demonstrate robust exception handling by addressing various error scenarios, such as:
    • Invalid marks (values less than 0 or greater than 100)
    • Null or missing data inputs
    • Other runtime errors during data entry or processing
The program should incorporate key Java exception-handling mechanisms, including:
    • Utilization of built-in exceptions
    • Creation and implementation of a custom exception class (e.g., InvalidMarksException)
*/

package Lab_Assignment_2;

import java.util.Scanner;

// ---------- Custom Exception ----------
class InvalidMarksException extends Exception {
    public InvalidMarksException(String message) {
        super(message);
    }
}

// ---------- Student Class ----------
class Student {
    String name;
    int[] marks = new int[3];  // 3 subjects
    double avg;
    String result;

    public Student(String name) {
        this.name = name;
    }

    // Set marks with validations
    public void setMarks(int[] marks) throws InvalidMarksException {
        for (int m : marks) {
            if (m < 0 || m > 100) {
                throw new InvalidMarksException("Marks must be between 0 and 100!");
            }
        }
        this.marks = marks;
    }

    // Compute average
    public void calculateAverage() {
        avg = (marks[0] + marks[1] + marks[2]) / 3.0;
        result = (avg >= 40) ? "PASS" : "FAIL";
    }

    // Display student info
    public void display() {
        System.out.println("\n----- STUDENT RESULT -----");
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks[0] + ", " + marks[1] + ", " + marks[2]);
        System.out.println("Average: " + avg);
        System.out.println("Result: " + result);
    }
}

// ---------- Main Class ----------
public class StudentResultManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            // Take student name
            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            if (name == null || name.trim().isEmpty()) {
                throw new NullPointerException("Name cannot be empty!");
            }

            Student s = new Student(name);

            int[] marks = new int[3];

            System.out.println("Enter marks for 3 subjects:");

            for (int i = 0; i < 3; i++) {
                System.out.print("Subject " + (i + 1) + ": ");
                
                // Handle input mismatch
                try {
                    marks[i] = sc.nextInt();
                } catch (Exception e) {
                    throw new RuntimeException("Invalid input! Please enter numeric marks.");
                }
            }

            // Validate and set marks (may throw custom exception)
            s.setMarks(marks);

            // Calculate average + determine pass/fail
            s.calculateAverage();

            // Display result
            s.display();

        } catch (InvalidMarksException e) {
            System.out.println("ERROR: " + e.getMessage());

        } catch (NullPointerException e) {
            System.out.println("ERROR: Required information missing! " + e.getMessage());

        } catch (RuntimeException e) {
            System.out.println("ERROR: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Unexpected Error Occurred: " + e);

        } finally {
            System.out.println("\nProgram finished. Closing resources...");
            sc.close();
        }
    }
}

