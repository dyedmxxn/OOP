public class PhoneNotification implements Notifications {
    private String phoneNumber;

    public PhoneNotification(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void message() {
        System.out.printf("Sending notification via the following phone number: +380%s\n", phoneNumber);
        if(phoneNumber.length() == 9) {
            System.out.println("Success!");
        }
        else {
            System.out.println("Invalid phone number!");
        }
    }
}
