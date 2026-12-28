package geometryAbstraction;

public interface Shape {
    double calculateArea();
    default double calculatePerimeter(){
        return 0;
    }
    void showInfo();
}
