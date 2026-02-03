class Area {
    double area(int side) {
        return side * side; // square
    }

    double area(int length, int breadth) {
        return length * breadth; // rectangle
    }

    double area(double radius) {
        return Math.PI * radius * radius; // circle
    }

    public static void main(String[] args) {
        Area a = new Area();
        System.out.println("Square area: " + a.area(5));
        System.out.println("Rectangle area: " + a.area(4, 6));
        System.out.println("Circle area: " + a.area(3.0));
    }
}