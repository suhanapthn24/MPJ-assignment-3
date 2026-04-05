import java.util.Scanner;

class Shapes {
    double length, breadth, radius;

    Shapes(double l, double b) {
        length = l;
        breadth = b;
    }

    Shapes(double r) {
        radius = r;
    }

    void area(double l, double b) {
        System.out.println("Area of Rectangle = " + (l * b));
    }

    void area(double r) {
        System.out.println("Area of Circle = " + (3.14 * r * r));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length of rectangle: ");
        double l = sc.nextDouble();

        System.out.print("Enter breadth of rectangle: ");
        double b = sc.nextDouble();

        Shapes rect = new Shapes(l, b);
        rect.area(l, b);

        System.out.print("\nEnter radius of circle: ");
        double r = sc.nextDouble();

        Shapes circle = new Shapes(r);
        circle.area(r);

        sc.close();
    }
}