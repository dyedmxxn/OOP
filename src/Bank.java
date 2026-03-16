import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Bank {
    private ArrayList<BankAccount> accounts;

    public Bank(ArrayList<BankAccount> accounts) {
        this.accounts = accounts;
    }

    public ArrayList<BankAccount> getAccounts() {
        return accounts;
    }

    public void createAccount() {
        Random rnd = new Random();
        //generate card number(from the smallest 16-digit number to the smallest 17-digit number)
        long cardNumber = rnd.nextLong(1000000000000000L, 10000000000000000L);
        String cardNumberParsed = Long.toString(cardNumber);

        double balance = Math.round(rnd.nextDouble(100.0, 100000.0) * 100.0) / 100.0;

        ArrayList<String> names = new ArrayList<>(List.of("John", "Bethany", "Sam", "Vovp", "Christina", "James", "Emilia"));
        String name = names.get(rnd.nextInt(0, 7));

        int age = rnd.nextInt(18, 100);

        BankAccount account = new BankAccount(cardNumberParsed, balance, name, age);
        accounts.add(account);
    }

    public BankAccount getAccount(long creditCardNumber) {
        String creditCardNumberString = Long.toString(creditCardNumber);
        for(int i = 0; i < accounts.size(); i++) {
            if(accounts.get(i).getAccountNumber().equals(creditCardNumberString)) {
                return accounts.get(i);
            }
        }
        System.out.printf("Account with %s credit card number was not found!\n", creditCardNumberString);
        return null;
    }

    public void printAllAccounts() {
        for(int i = 0; i < accounts.size(); i++) {
            BankAccount currentAccount = accounts.get(i);
            System.out.printf("Name: %s | Age: %d | Credit Card Number: %s | Balance: %.2f$\n", currentAccount.getOwnerName(), currentAccount.getOwnerAge(), currentAccount.getAccountNumber(), currentAccount.getBalance());
        }
    }

    public void transferFunds(BankAccount fromAccount, BankAccount toAccount, double amount) {
        double withdraw = fromAccount.withdraw(amount);
        toAccount.deposit(withdraw);
        System.out.printf("%s transferred %.2f$ to %s's account\n", fromAccount.getOwnerName(), withdraw, toAccount.getOwnerName());
    }
}
