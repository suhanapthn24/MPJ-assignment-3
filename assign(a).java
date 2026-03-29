class Shapes {
    double length, breadth, radius;

    // Constructor for Rectangle
    Shapes(double l, double b) {
        length = l;
        breadth = b;
    }

    // Constructor for Circle
    Shapes(double r) {
        radius = r;
    }

    // Method overloading - Area of Rectangle
    void area(double l, double b) {
        System.out.println("Area of Rectangle = " + (l * b));
    }

    // Method overloading - Area of Circle
    void area(double r) {
        System.out.println("Area of Circle = " + (3.14 * r * r));
    }

    public static void main(String[] args) {
        Shapes rect = new Shapes(5, 4);
        rect.area(5, 4);

        Shapes circle = new Shapes(3);
        circle.area(3);
    }
}