class Shape {
    String color;

    // Constructor
    Shape(String color) {
        this.color = color;
    }
}

class CircleShape extends Shape {
    double radius;

    // Constructor
    CircleShape(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    double calculateArea() {
        return Math.PI * radius * radius;
    }

    public static void main(String[] args) {
        CircleShape circle = new CircleShape("Red", 5.0);
        System.out.println("Color: " + circle.color);
        System.out.println("Area: " + circle.calculateArea());
    }
}

class RectangleShape extends Shape {
    double length;
    double width;

    // Constructor
    RectangleShape(String color, double length, double width) {
        super(color);
        this.length = length;
        this.width = width;
    }

    double calculateArea() {
        return length * width;
    }

    public static void main(String[] args) {
        RectangleShape rect = new RectangleShape("Blue", 4.0, 3.0);
        System.out.println("Color: " + rect.color);
        System.out.println("Area: " + rect.calculateArea());
    }
}