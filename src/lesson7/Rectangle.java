package geometryAbstraction;

public class Rectangle implements  Shape{
    
    private double height;
    private double width;
    

    public Rectangle(double height, double width) {
        this.height = height;
        this.width = width;
    }
    
    public Rectangle() {
    }
    
    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }
    

    @Override
    public double calculateArea() {
        return height*width;
    }

    @Override
    public double calculatePerimeter() {
        return 2*(height*width);
    }

    @Override
    public void showInfo() {
       System.out.println("Area of rectangle is " + calculateArea()); 
       System.out.println("Perimeter rectangle is " + calculatePerimeter());
    }
}
