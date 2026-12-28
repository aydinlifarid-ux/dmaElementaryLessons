package geometryAbstraction;

public class Main {
    public static void main(String[] args) {
        Circle circle = new Circle(
            2
        );
        Rectangle rectangle = new Rectangle(
            3,4
        );
        circle.showInfo();
        rectangle.showInfo();
    }
}
