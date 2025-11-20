/* Question: Write a Java program to implement hierarchical inheritance. Create a base class Shape with a method area(). Derive two classes, Circle and Rectangle, from Shape. Override the area() method in both subclasses to calculate and display the area of a circle and a rectangle, respectively. Use appropriate constructors to initialize the attributes (radius for the circle, length, and width for the rectangle). */

class Shape {
    public void area() {
        System.out.println("This method calculates the area of a shape and will be overridden by the child classes.");
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(double r) {
        this.radius = r;
    }

    @Override
    public void area() {
        double circleArea = Math.PI * radius * radius;
        System.out.println("Area of the Circle: " + circleArea);
    }
}

class Rectangle extends Shape {
    private double length;
    private double width;

    public Rectangle(double l, double w) {
        this.length = l;
        this.width = w;
    }

    @Override
    public void area() {
        double rectangleArea = length * width;
        System.out.println("Area of the Rectangle: " + rectangleArea);
    }
}

public class AreaCalculator {
    public static void main(String[] args) {

        Circle newCir = new Circle(7.5);
        
        Rectangle newRec = new Rectangle(10.0, 5.0);
        
        newCir.area();
        newRec.area();
    }
}