package lesson8RomanToInt;

public class ServiceImpl implements Service {

    @Override
    public int rumToInt(String rum) {
        String rumIgnore = rum.toUpperCase();
        int result = 0;
        int current =0;
        int previous =0;
        for (int i = rum.length()-1; i >=0 ; i--) {
            switch(rumIgnore.charAt(i)){
                case 'M' -> current = 1000;
                case 'D' -> current = 500;
                case 'C' -> current = 100;
                case 'L' -> current = 50;
                case 'X' -> current = 10;
                case 'V' -> current = 5;
                case 'I' -> current =1;
                default -> System.out.println("Wrong choice! ");
            }
            if(current<previous){
                result -= current;
            }else{
                result += current;
            }
            previous = current;
        }
        return result;
    }
}