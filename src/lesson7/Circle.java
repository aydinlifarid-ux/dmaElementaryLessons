package geometryAbstraction;

public class Circle implements Shape{
    
    private double radius;
    
    public Circle(double radius) {
        this.radius = radius;
    }
    
    public Circle() {
    }
    
    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }
    

    @Override
    public double calculateArea() {
        return 2*3.14*radius;
    }

    @Override
    public void showInfo() {
        System.out.println("Area of circle is " + calculateArea());
    }
}
