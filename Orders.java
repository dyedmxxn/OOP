public interface Orders {
    void addItem(Item item);
    double total();
    void checkout();
}
