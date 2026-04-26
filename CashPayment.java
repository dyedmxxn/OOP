public class CashPayment implements Payments {
    private double cashProvided;

    public CashPayment(double cashProvided) {
        this.cashProvided = cashProvided;
    }

    @Override
    public boolean pay(double amount) {
        if (cashProvided >= amount) {
            double change = cashProvided - amount;
            System.out.printf("Paid with cash. Amount due: %.2f$\n", amount);
            System.out.printf("Cash provided: %.2f$\n", cashProvided);
            System.out.printf("Change returned: %.2f$\n", change);
            return true;
        } else {
            System.out.printf("Payment failed: Not enough cash provided. (Short by %.2f$)\n", (amount - cashProvided));
            return false;
        }
    }
}
