public class CardPayment implements Payments {
    private String cardNumber;
    private String cardHolderName;

    public CardPayment(String cardNumber, String cardHolderName) {
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
    }

    @Override
    public boolean pay(double amount) {
        System.out.printf("Connecting to bank for card %s\n", cardNumber);
        System.out.printf("Charging %s the amount of %.2f$\n", cardHolderName, amount);
        System.out.println("Transaction successful!");
        return true;
    }
}
