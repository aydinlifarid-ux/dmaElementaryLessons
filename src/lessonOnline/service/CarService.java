package lessonOnline.service;

import utils.CustomUtils;
import lessonOnline.model.Car;
import lessonOnline.serviceImpl.common;

public class CarService implements common {
    
    Car car = new Car();

    @Override
    public void create() {
        System.out.println("Enter car brand : ");
        car.setBrand(CustomUtils.inputText());
        System.out.println("Enter car model : ");
        car.setModel(CustomUtils.inputText());
        System.out.println("Enter car colour : ");
        car.setColour(CustomUtils.inputText());
        System.out.println("Enter car transmisson : ");
        car.setTransmisson(CustomUtils.inputText());
        System.out.println("Successfully created!");
    }

    @Override
    public void getInfo() {
       System.out.println( "Car brand is " + car.getBrand() + "\n"
                        + "Car model is " + " " + car.getModel() + "\n"
                        + "Car colour is " + car.getColour() + "\n"
                        + "Car transmission is " + car.getTransmisson());
    }
}
