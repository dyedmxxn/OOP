import java.util.ArrayList;

public class Order implements Orders {
    private ArrayList<Item> items;
    private double total;
    private Payments paymentMethod;
    private Notifications notificationService;

    public Order(Payments paymentMethod, Notifications notificationService) {
        this.items = new ArrayList<>();
        this.total = 0;
        this.paymentMethod = paymentMethod;
        this.notificationService = notificationService;
    }

    @Override
    public void addItem(Item item) {
        items.add(item);
        this.total += item.getPrice();
    }

    @Override
    public double total() {
        double finalTotal = this.total;
        return finalTotal;
    }

    @Override
    public void checkout() {
        System.out.println("Order: ");
        for(int i = 0; i < items.size(); i++) {
            System.out.printf("%d. %s %.2f$\n", (i + 1), items.get(i).getName(), items.get(i).getPrice());
        }
        System.out.printf("Total: %.2f$\n", total());

        paymentMethod.pay(total());
        notificationService.message();
    }
}
