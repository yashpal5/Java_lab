/* Question: Design and implement a Java program to demonstrate multilevel inheritance using Student, Marks, and Result classes.
    1. Create a base class Student to store basic student details such as rollNo, name, and course.
    2. Derive a subclass Marks from Student to store marks of three subjects.
    3. Create another subclass Result derived from Marks to calculate the total marks percentage, and grade based on the marks entered.
    4. Implement the following functionalities:
        o Accept details of a student and their marks using constructors or methods.
        o Calculate total marks and percentage in the Result class.
        o Assign a grade based on the percentage using the following criteria:
            ▪ 90% and above → Grade A
            ▪ 75% to 89% → Grade B
            ▪ 50% to 74% → Grade C
            ▪ Below 50% → Grade D
    5. Display the complete student information along with total marks, percentage, and grade. */

import Lab_Assignment_1.Student;

class Student {
    protected int rollNo;
    protected String name;
    protected String course;

    public Student(int rollNo, String name, String course) {
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
    }

    protected void displayStudentDetails() {
        System.out.println("Roll No: " + this.rollNo);
        System.out.println("Name: " + this.name);
        System.out.println("Course: " + this.course);
    }
}

class Marks extends Student {
    protected int subject1;
    protected int subject2;
    protected int subject3;

    public Marks(int rollNo, String name, String course, int s1, int s2, int s3) {
        super(rollNo, name, course); 
        this.subject1 = s1;
        this.subject2 = s2;
        this.subject3 = s3;
    }
    
    protected void displayMarks() {
        System.out.println("Marks of Subject 1: " + subject1);
        System.out.println("Marks of Subject 2: " + subject2);
        System.out.println("Marks of Subject 3: " + subject3);
    }
}

class Result extends Marks {
    private int totalMarks;
    private double percentage;
    private char grade;

    public Result(int rollNo, String name, String course, int s1, int s2, int s3) {
        super(rollNo, name, course, s1, s2, s3); 
    }

    public void calculate() {
        this.totalMarks = this.subject1 + this.subject2 + this.subject3;
        // Assuming maximum marks for each subject is 100
        this.percentage = (this.totalMarks / 300.0) * 100;

        if (percentage >= 90) {
            grade = 'A';
        } else if (percentage >= 75) {
            grade = 'B';
        } else if (percentage >= 50) {
            grade = 'C';
        } else {
            grade = 'D';
        }
    }

    public void displayReport() {
        System.out.println("--- Student Report Card ---");
        displayStudentDetails(); // Method from Student class
        displayMarks();          // Method from Marks class
        System.out.println("Total Marks: " + totalMarks);
        System.out.println("Percentage: " + percentage + "%");
        System.out.println("Grade: " + grade);
        System.out.println("---------------------------");
    }
}

/**
 * Main class to run the program.
 */
public class StudentResultSystem {
    public static void main(String[] args) {
        // Create an object of the Result class, which has inherited all properties
        // and methods from Student and Marks.
        Result studentResult = new Result(101, "John Doe", "Computer Science", 92, 85, 78);

        // Calculate the result
        studentResult.calculate();

        // Display the complete report
        studentResult.displayReport();
    }
}