import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<BankAccount> accounts = new ArrayList<>();
        Bank bank = new Bank(accounts);

        bank.createAccount();
        bank.createAccount();
        bank.createAccount();
        System.out.println("-------------------------------");

        bank.printAllAccounts();
        System.out.println("-------------------------------");

        long creditCardNumber = longInput("Enter credit card number: ");
        BankAccount account2 = bank.getAccount(creditCardNumber);
        if(account2 != null) {
            account2.checkBalance();
        }
        else {
            System.out.println("Couldn't check account's balance: incorrect account information");
        }
        System.out.println("-------------------------------");

        long fromNumber = longInput("Enter credit card number to transfer FROM: ");
        long toNumber = longInput("Enter credit card number to transfer TO: ");
        BankAccount fromAccount = bank.getAccount(fromNumber);
        BankAccount toAccount = bank.getAccount(toNumber);

        if(fromAccount != null && toAccount != null) {
            fromAccount.checkBalance();
            toAccount.checkBalance();

            bank.transferFunds(fromAccount, toAccount, 67.67);

            fromAccount.checkBalance();
            toAccount.checkBalance();
        }
        else {
            System.out.println("Transfer canceled: One or both bank accounts information is incorrect!");
        }
        System.out.println("-------------------------------");

//        ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣤⣤⡀
//⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿
//⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢿⣿⣿⠟⠀
//⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⠻⣿⣷⣄
//⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣴⣶⣿⡆⠀⠀⠉⠉⠀⠈⣶⡆⠀
//⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⢻⣷⠀
//⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⡿⠟⠀⠀⠀⠀⠀⠀⠀⣸⣿⡄
//⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠙⣿⣷
//⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⠛⠃⠀⠀⠀⠀⠀⠀⠀⠀⢰⣾⣿⠏
//⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣧⡔⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⠟⠁
//⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⠇
//        Ah sh#t, here we go again.

        BankAccount account0 = bank.getAccount(fromNumber);
        if(account0 != null) {
            account0.checkBalance();
            account0.updateOwnerInfo();
            account0.checkBalance();
        }
        else{
            System.out.println("Couldn't update account's information: initial bank account information is incorrect");
        }
        System.out.println("-------------------------------");

        bank.printAllAccounts();
        System.out.println("-------------------------------");
    }

    public static void sleep(int time) {
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static int intInput(String text) {
        Scanner scn = new Scanner(System.in);
        int num;
        while (true) {
            try {
                System.out.print(text);
                num = scn.nextInt();
                return num;
            } catch (InputMismatchException e) {
                System.out.println("You can only enter integer!");
                scn.next();
            }
        }
    }

    public static long longInput(String text) {
        Scanner scn = new Scanner(System.in);
        long num;
        while (true) {
            try {
                System.out.print(text);
                num = scn.nextLong();
                return num;
            } catch (InputMismatchException e) {
                System.out.println("You can only enter integer!");
                scn.next();
            }
        }
    }
}