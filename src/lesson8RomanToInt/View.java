package lesson8RomanToInt;

import utils.CustomUtils;

public class View {
    public void menu(){
        ServiceImpl s = new ServiceImpl();
        System.out.println("Menu : ");
        System.out.println("Choose an option ");
        System.out.println("1 for rum to int");
        int menu =CustomUtils.inputNumInt();
        CustomUtils.inputText();
        switch(menu){
            case 1 -> {
                System.out.println("Enter roman num :");
                String rum = CustomUtils.inputText();
                System.out.println(s.rumToInt(rum));
            }
            default -> System.out.println("Wrong choice! ");
        }
    }
}
