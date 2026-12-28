package lessonOnline.view;

import lessonOnline.service.CarService;
import utils.CustomUtils;

public class View {
    CarService carService = new CarService();
    public void menu() {
        System.out.println("Choose operation to do : \n" 
        + "1 to create a vehicle \n"
        + "2 to get information about vehicle \n" 
        + "3 to update information about vehicle");
        int operation = CustomUtils.inputNumInt();
        CustomUtils.inputText();
        switch (operation) {
            case 1 -> carService.create();
            case 2 -> carService.getInfo();
            case 3 -> carService.updateInfo();
            default -> System.out.println("Wrong choice ! \n Try again ! ");
        }
        menu();
    }
}
