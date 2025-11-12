import java.util.Scanner;

// Rectangle class definition
class Rectangle {
    double length;
    double width;

    // Constructor to initialize fields
    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    // Method to calculate the area
    double calculateArea() {
        return length * width;
    }
}

// Main class to demonstrate the Rectangle class
public class RectangleDemo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Get rectangle dimensions from user
        System.out.print("Enter the length of the rectangle: ");
        double length = input.nextDouble();

        System.out.print("Enter the width of the rectangle: ");
        double width = input.nextDouble();

        input.close();

        // Create a Rectangle object
        Rectangle rect = new Rectangle(length, width);

        // Display the area
        System.out.println("The area of the rectangle is: " + rect.calculateArea());
    }
}