package labwork3;

// Parent class (superclass)
class Figure1 {
    double dim1;
    double dim2;

    Figure1(double a, double b) {
        dim1 = a;
        dim2 = b;
    }

    // Method to be overridden
    double area() {
        System.out.println("Area of figure is undefined.");
        return 0;
    }
}

// Rectangle subclass
class Rectangle extends Figure1 {
    Rectangle(double a, double b) {
        super(a, b); // calling parent constructor
    }

    // overriding area method
    double area() {
        return dim1 * dim2;
    }
}

// Triangle subclass
class Triangle extends Figure1 {
    Triangle(double a, double b) {
        super(a, b);
    }

    // overriding area method
    double area() {
        return (dim1 * dim2) / 2;
    }
}

// Main class
public class RunTimePolymorphismDemo {
    public static void main(String[] args) {
        Figure1 f;  // reference of superclass

        f = new Rectangle(10, 5);   // Rectangle object assigned
        System.out.println("Area of Rectangle: " + f.area());

        f = new Triangle(10, 5);   // Triangle object assigned
        System.out.println("Area of Triangle: " + f.area());
    }
}
