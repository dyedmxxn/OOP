public class User implements Observer {
    private String username;

    public User(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    @Override
     public void update(String creator, String post) {
        System.out.printf("User \"%s\", the creator you follow - \"%s\", has just published a new post: %s\n", username, creator, post);
    }
}
