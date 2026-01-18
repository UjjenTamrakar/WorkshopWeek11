package Week11;

public class ShapeMain {

    public static void main(String[] args) {

        Shape[] shapes = new Shape[2];

        shapes[0] = new Rectangle(15, 19);
        shapes[1] = new Circle(10);

        for (int i = 0; i < shapes.length; i++) {
            shapes[i].draw();
            shapes[i].displayShapeInfo();
        }
    }
}
