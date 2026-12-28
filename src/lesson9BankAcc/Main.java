package lesson9BankAcc;

public class Main {
    public static void main(String[] args) {
    BankAcc bankAcc = new BankAcc("John","4101************4000");
    bankAcc.showInfo();
    System.out.println("------");
    bankAcc.withdraw(0);
    bankAcc.withdraw(100);
    bankAcc.addBalance(1000);
    bankAcc.withdraw(200);
    bankAcc.showInfo();
}
}