abstract class Shape {
    abstract void area();

    void display() {
        System.out.println("This is a shape.");
    }
}

class Rectangle extends Shape {
    int length, breadth;

    Rectangle(int l, int b) {
        length = l;
        breadth = b;
    }

    @Override
    void area() {
        System.out.println("Rectangle Area: " + (length * breadth));
    }
}

class Circle extends Shape {
    double radius;

    Circle(double r) {
        radius = r;
    }

    @Override
    void area() {
        System.out.println("Circle Area: " + (3.14 * radius * radius));
    }
}

public class AbstractClass {
    public static void main(String[] args) {
        Shape s1 = new Rectangle(5, 4);
        Shape s2 = new Circle(3.5);

        s1.display();
        s1.area();

        s2.display();
        s2.area();
    }
}
