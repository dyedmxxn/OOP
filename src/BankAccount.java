import java.util.InputMismatchException;
import java.util.Scanner;

import static java.lang.Thread.sleep;

public class BankAccount {
    private String accountNumber;
    private double balance;
    private String ownerName;
    private int ownerAge;

    public BankAccount(String accountNumber, double balance, String ownerName, int ownerAge) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.ownerName = ownerName;
        this.ownerAge = ownerAge;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public int getOwnerAge() {
        return ownerAge;
    }

    public void setOwnerAge(int ownerAge) {
        if(ownerAge < 18) {
            System.out.println("To own a bank account you must be 18 year-old or older!");
        }
        else {
            this.ownerAge = ownerAge;
        }
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            balance = Math.round(balance * 100.0) / 100.0;
        }
    }

    public double withdraw(double amount) {
        amount = Math.abs(amount);
        double withdrawMoney = amount;
        if(amount <= balance && amount > 0) {
            balance -= amount;
            balance = Math.round(balance * 100.0) / 100.0;
            return Math.round(withdrawMoney * 100.0) / 100.0;
        }
        else {
            System.out.println("You don't have enough money on your bank account!");
            return 0.0;
        }
    }

    public void checkBalance() {
        System.out.printf("%s's(%d y.o.) balance: %.2f$\n", ownerName, ownerAge, balance);
        Main.sleep(3000);
    }

    public void updateOwnerInfo() {
        Scanner scn = new Scanner(System.in);

        System.out.printf("Enter new name: ");
        String newName = scn.nextLine();
        setOwnerName(newName);

        int newAge = Main.intInput("Enter new age: ");
        setOwnerAge(newAge);
    }
}
