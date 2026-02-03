class ShapeOverride {
    double area() {
        return 0;
    }
}

class CircleOverride extends ShapeOverride {
    double radius;

    CircleOverride(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }
}

class RectangleOverride extends ShapeOverride {
    double length, width;

    RectangleOverride(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    double area() {
        return length * width;
    }
}

class ShapeAreaDemo {
    public static void main(String[] args) {
        ShapeOverride s1 = new CircleOverride(5.0);
        ShapeOverride s2 = new RectangleOverride(4.0, 3.0);

        System.out.println("Circle area: " + s1.area());
        System.out.println("Rectangle area: " + s2.area());
    }
}