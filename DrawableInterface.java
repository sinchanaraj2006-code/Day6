interface Drawable {
    void draw();
}

class CircleDraw implements Drawable {
    @Override
    public void draw() {
        System.out.println("Drawing a circle");
    }
}

class TriangleDraw implements Drawable {
    @Override
    public void draw() {
        System.out.println("Drawing a triangle");
    }
}

class DrawableDemo {
    public static void main(String[] args) {
        Drawable circle = new CircleDraw();
        Drawable triangle = new TriangleDraw();

        circle.draw();
        triangle.draw();
    }
}