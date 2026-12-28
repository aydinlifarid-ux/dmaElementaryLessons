package lessonOnline.model;

import lessonOnline.model.Vehicle;

public class Car extends Vehicle {
    private String transmisson;
    
    

    public Car(String name, String model, String colour, String transmission) {
        super(name, model, colour);
        this.transmisson = transmisson;
    }



    public String getTransmisson() {
        return transmisson;
    }



    public void setTransmisson(String transmisson) {
        this.transmisson = transmisson;
    }
    
    public Car() {
        this(null,null,null,null);
    }
}
