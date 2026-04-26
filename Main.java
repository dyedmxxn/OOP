public class Main {
    public static void main(String[] args) {
        System.out.println("========== ORDER 1 ==========");
        Payments cashPayment = new CashPayment(20.00);
        Notifications emailNotif = new EmailNotification("customer@gmail.com");

        Order order1 = new Order(cashPayment, emailNotif);

        order1.addItem(new Item("Latte", 4.50));
        order1.addItem(new Item("Croissant", 3.25));

        order1.checkout();

        System.out.println("\n========== ORDER 2 ==========");
        Payments cardPayment = new CardPayment("1234-5678-9012-3456", "John Doe");
        Notifications phoneNotif = new PhoneNotification("123456789");

        Order order2 = new Order(cardPayment, phoneNotif);

        order2.addItem(new Item("Espresso", 2.50));
        order2.addItem(new Item("Cheesecake", 6.00));
        order2.addItem(new Item("Water", 1.00));

        order2.checkout();
    }
}