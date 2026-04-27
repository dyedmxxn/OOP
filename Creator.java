import java.util.ArrayList;

public class Creator implements Observable {
    private String nickname;
    private int postCount;
    private ArrayList<Observer> subscribers;

    public Creator(String nickname) {
        this.nickname = nickname;
        this.postCount = 0;
        this.subscribers = new ArrayList<>();
    }

    public String getNickname() {
        return nickname;
    }

    public int getPostCount() {
        return postCount;
    }

    public ArrayList<Observer> getSubscribers() {
        return subscribers;
    }

    @Override
    public void add(Observer user) {
        subscribers.add(user);
    }

    @Override
    public void remove(Observer user) {
        subscribers.remove(user);
    }

    @Override
    public void notifyUser(String post) {
        for(int i = 0; i < subscribers.size(); i++) {
            subscribers.get(i).update(nickname, post);
        }
    }

    public void publishPost(String post) {
        this.postCount += 1;
        System.out.printf("Creator \"%s\" has just published a new post: %s\n", nickname, post);
        notifyUser(post);
    }
}
