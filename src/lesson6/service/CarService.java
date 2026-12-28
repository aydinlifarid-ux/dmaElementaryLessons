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
        System.out.println("Car brand is " + car.getBrand() + "\n"
            + "Car model is " + " " + car.getModel() + "\n"
            + "Car colour is " + car.getColour() + "\n"
            + "Car transmission is " + car.getTransmisson());
    }

    @Override
    public void updateInfo() {
        System.out.println("Enter car brand name to update : ");
        String newBrand = CustomUtils.inputText();
        if(car.getBrand()==null){
            System.out.println("Wrong input!");
            return;
        }
        if (car.getBrand().equalsIgnoreCase(newBrand)) {
            System.out.println("Car brand is already exists! ");
            return;
        }
        car.setBrand(newBrand);
        
        System.out.println("Enter car model name to update : ");
        String newModel = CustomUtils.inputText();
        if(car.getModel()==null){
            System.out.println("Wrong input! ");
            return;
        }
        if (car.getModel().equalsIgnoreCase(newModel)) {
            System.out.println("Car model is already exists! ");
            return;
        }
        car.setModel(newModel);
        
        System.out.println("Enter car colour name to update : ");
        String newColour = CustomUtils.inputText();
        if(car.getColour()==null){
            System.out.println("Wrong input! ");
            return;
        }
        if (car.getColour().equalsIgnoreCase(newColour)) {
            System.out.println("Car colour is already exists! ");
            return;
        }
        car.setColour(newColour);
        
        System.out.println("Enter car transmisson name to update : ");
        String newTransmission = CustomUtils.inputText();
        if(car.getTransmisson()==null){
            System.out.println("Wrong input! ");
            return;
        }
        if (car.getTransmisson().equalsIgnoreCase(newTransmission)) {
            System.out.println("Car transmisson is already exists! ");
            return;
        }
        car.setTransmisson(newTransmission);
    } 
}
