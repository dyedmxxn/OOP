public class EmailNotification implements Notifications {
    private String email;

    public EmailNotification(String email) {
        this.email = email;
    }

    @Override
    public void message() {
        System.out.printf("Sending notification to specified email: %s\n", email);
        if(email.contains("@")) {
            System.out.println("Success!");
        }
        else {
            System.out.println("Invalid email!");
        }
    }
}
