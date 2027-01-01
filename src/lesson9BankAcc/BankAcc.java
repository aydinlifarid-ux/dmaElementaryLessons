package lesson9BankAcc;

public class BankAcc {
    private final String ownerName;
    private final String accNumber;
    private double balance;

    public BankAcc(String ownerName, String accNumber) {
        this.ownerName = ownerName;
        this.accNumber = accNumber;
        this.balance = 0;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getAccNumber() {
        return accNumber;
    }


    public double getBalance() {
        return balance;
    }

    public void addBalance(double amount) {
        if (amount <= 0) {
            System.out.println("Wrong input! Amount must be more than 0!");
            return;
        }
        balance += amount;
        System.out.println("Successful operation : " + amount);
        System.out.println("Balance is : " + balance);
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Wrong input! Input must be more than 0!");
        } else if (amount > balance) {
            System.out.println("Amount can not be more than balance!");
        } else {
            balance -= amount;
            System.out.println("Successful operation : " + amount);
            System.out.println("Balance is : " + balance);
        }
    }

    public void showInfo() {
        System.out.println("Owner name is : " + getOwnerName());
        System.out.println("Account number is : " + getAccNumber());
        System.out.println("Balance is : " + getBalance() + "AZN");
    }
}
