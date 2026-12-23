package lessonOnline;

import lessonOnline.service.CarService;

public class Main{
    public static void main(String[] args) {
        CarService carService = new CarService();
        carService.create();
        carService.getInfo();
    }
}