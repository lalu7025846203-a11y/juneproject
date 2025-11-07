package methodconstructorwork;

public class Circle {

    double radius;

    // Constructor to initialize radius
    Circle(double r) {
        radius = r;
    }

    // Method to calculate area
    double getArea() {
        return Math.PI * radius * radius;
    }

    // Method to display circle details
    void display() {
        System.out.println("Radius: " + radius + ", Area: " + getArea());
    }

    public static void main(String[] args) {
        // Create three circle objects with different radius values
        Circle c1 = new Circle(2.0);
        Circle c2 = new Circle(12);
        Circle c3 = new Circle(24);

        // Display details of each circle
        System.out.println("Circle 1:");
        c1.display();

        System.out.println("Circle 2:");
        c2.display();

        System.out.println("Circle 3:");
        c3.display();
    }
}
