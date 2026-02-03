abstract class ShapeAbstract {
    abstract double area();

    void display() {
        System.out.println("This is a shape");
    }
}

class CircleAbstract extends ShapeAbstract {
    double radius;

    CircleAbstract(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

class RectangleAbstract extends ShapeAbstract {
    double length, width;

    RectangleAbstract(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    double area() {
        return length * width;
    }
}

class ShapeDemo {
    public static void main(String[] args) {
        ShapeAbstract circle = new CircleAbstract(5.0);
        ShapeAbstract rect = new RectangleAbstract(4.0, 3.0);

        circle.display();
        System.out.println("Circle area: " + circle.area());

        rect.display();
        System.out.println("Rectangle area: " + rect.area());
    }
}