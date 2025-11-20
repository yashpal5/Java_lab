/*
Create a library management system where different types of users have different borrowing privileges.
    • Create a superclass LibraryUser with attributes like userId and name, and a method maxBooksAllowed().
    • Subclasses Student, Teacher, and Researcher should override maxBooksAllowed() to specify different borrowing limits.
    • In the main program:
        o Maintain a collection of library users.
        o Display the borrowing limits dynamically using overridden methods.
        o Generate a report of issued books and write it to a text file.
*/

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

// ---------------- Superclass ----------------

class LibraryUser {
    String userId;
    String name;

    LibraryUser(String userId, String name) {
        this.userId = userId;
        this.name = name;
    }

    int maxBooksAllowed() {
        return 0;  // default (should be overridden)
    }
}

// ---------------- Subclasses ----------------

class Student extends LibraryUser {
    Student(String userId, String name) {
        super(userId, name);
    }

    @Override
    int maxBooksAllowed() {
        return 3;
    }
}

class Teacher extends LibraryUser {
    Teacher(String userId, String name) {
        super(userId, name);
    }

    @Override
    int maxBooksAllowed() {
        return 7;
    }
}

class Researcher extends LibraryUser {
    Researcher(String userId, String name) {
        super(userId, name);
    }

    @Override
    int maxBooksAllowed() {
        return 10;
    }
}

// ---------------- Main Program ----------------

public class LibraryManagementSystem {

    public static void main(String[] args) {

        // Collection of library users
        ArrayList<LibraryUser> users = new ArrayList<>();

        users.add(new Student("S101", "Yash"));
        users.add(new Teacher("T202", "Ayush"));
        users.add(new Researcher("R303", "Rudra"));

        System.out.println("----- Borrowing Limits -----");

        // Display borrowing limits dynamically
        for (LibraryUser u : users) {
            System.out.println(
                u.name + " (" + u.getClass().getSimpleName() + ") can borrow: "
                + u.maxBooksAllowed() + " books"
            );
        }

        // ---------- Write Issued Books Report into File ----------

        try {
            FileWriter fw = new FileWriter("report.txt");

            fw.write("----- Library Issued Books Report -----\n\n");

            for (LibraryUser u : users) {
                fw.write("User ID: " + u.userId + "\n");
                fw.write("Name: " + u.name + "\n");
                fw.write("User Type: " + u.getClass().getSimpleName() + "\n");
                fw.write("Max Books Allowed: " + u.maxBooksAllowed() + "\n");
                fw.write("---------------------------------------\n\n");
            }

            fw.close();
            System.out.println("\nReport generated successfully: report.txt");

        } catch (IOException e) {
            System.out.println("Error writing report: " + e.getMessage());
        }
    }
}

