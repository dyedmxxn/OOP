public interface Observable {
    void add(Observer user);
    void remove(Observer user);
    void notifyUser(String post);
}
