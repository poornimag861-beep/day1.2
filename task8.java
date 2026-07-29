abstract class Shape {

    abstract void calculateArea();
}


class Circle extends Shape {

    double radius = 5;

    void calculateArea() {

        double area = Math.PI * radius * radius;

        System.out.println("Circle Area: " + area);
    }
}


class Rectangle extends Shape {

    int length = 10;
    int width = 5;

    void calculateArea() {

        int area = length * width;

        System.out.println("Rectangle Area: " + area);
    }
}


class Triangle extends Shape {

    int base = 10;
    int height = 5;

    void calculateArea() {

        double area = 0.5 * base * height;

        System.out.println("Triangle Area: " + area);
    }
}


public class task8 {

    public static void main(String[] args) {

        Shape s;

        s = new Circle();
        s.calculateArea();

        s = new Rectangle();
        s.calculateArea();

        s = new Triangle();
        s.calculateArea();
    }
}