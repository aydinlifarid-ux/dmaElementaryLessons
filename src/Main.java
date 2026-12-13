public class Main {
    public static void main(String[] args) {
        //Task1: İstifadəçidən iki ədəd və bir əməliyyat (+, -, *, /) götürün. switch ilə nəticəni hesablayin.
//        Lesson1.mathOp();

//        Task2: istifadecinin daxil etdiyi ayin nomresine gore onun nece gun olmasi ekrana cap edilsin
//        +
//        Task3: istifadecinin daxil etdiyi ayin nomresine gore onun hansi fesile aid olmasi cap edilsin
        System.out.println("Enter the month number 1-12");
        int month = CustomUtils.inputNumInt();
        if (month < 1 || month > 12) {
            System.out.println("Invalid month number");
        } else {
            Lesson1.getMonthName(month);
            Lesson1.getSeasonName(month);
            Lesson1.getCountOfDays(month);
            System.out.println(month + " - " + Lesson1.getMonthName(month) + " " + Lesson1.getCountOfDays(month) + " " + Lesson1.getSeasonName(month));
        }
//        Task 4: İstifadəçi bir hərf daxil edir. switch ilə onun qalın sait, incə sait və ya sait deyil olduğunu müəyyən edin.
//        System.out.println("Enter vowel : ");
//        char ch = CustomUtils.inputChar();
//        Lesson1.getVowels(ch);
//        System.out.println(ch + " " + Lesson1.getVowels(ch));
    }
}
