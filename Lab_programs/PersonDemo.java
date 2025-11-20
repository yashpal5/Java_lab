/*Create a Java class named Person with the following constructors:
    1. A default constructor that initializes the name to "Unknown" and age to 0.
    2. A parameterized constructor that initializes the name and age with given values.
    3. A copy constructor that creates a new Person object by copying the details from another Person object.
Include a method to display the person’s details. Write a program to create and display details of three Person objects: one using the default constructor, one using the parameterized constructor, and one using the copy constructor.*/

class Person {
    String name;
    int age;

    Person() {                            // 1. Default Constructor
        name = "Unknown";
        age = 0;
    }

    Person(String name, int age) {       // 2. Parameterized Constructor
        this.name = name;
        this.age = age;
    }

    Person(Person p) {                   // 3. Copy Constructor
        this.name = p.name;
        this.age = p.age;
    }

    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

public class PersonDemo {
    public static void main(String[] args) {

        Person p1 = new Person(); // Object using default constructor

        Person p2 = new Person("Yashpal", 20); // Object using parameterized constructor

        Person p3 = new Person(p2); // Object using copy constructor

        System.out.println("Person 1:");
        p1.display();

        System.out.println("Person 2:");
        p2.display();

        System.out.println("Person 3:");
        p3.display();
    }
}
