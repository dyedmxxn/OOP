public class Main {
    public static void main(String[] args) {
        //Create 3 Creator objects
        Creator techChannel = new Creator("TechGuru");
        Creator gamingChannel = new Creator("GamingKing");
        Creator vlogChannel = new Creator("DailyVlogs");

        //Create 7 User objects
        User user1 = new User("Alice");
        User user2 = new User("Bob");
        User user3 = new User("Charlie");
        User user4 = new User("David");
        User user5 = new User("Eve");
        User user6 = new User("Frank");
        User user7 = new User("Grace");

        //Subscribe users to different creators
        techChannel.add(user1);
        techChannel.add(user2);
        techChannel.add(user3);

        gamingChannel.add(user3); //Users can follow multiple creators at once, like here
        gamingChannel.add(user4);
        gamingChannel.add(user5);
        gamingChannel.add(user6);

        vlogChannel.add(user1); //here
        vlogChannel.add(user6); //and here
        vlogChannel.add(user7);

        //Create posts
        System.out.println("========== MORNING POSTS ==========");
        techChannel.publishPost("My full review of the new M4 MacBooks is up!");
        System.out.println("-----------------------------------");

        gamingChannel.publishPost("Going LIVE right now! Let's beat the final boss in Elden Ring.");
        System.out.println("-----------------------------------");

        vlogChannel.publishPost("Day in the life: Traveling to Tokyo, Japan!");
        System.out.println("-----------------------------------");
        System.out.println("=======================================\n");

        //Remove(unsubscribe) logic
        System.out.println("========== AFTERNOON UPDATES ==========");
        System.out.println("* Alice decides to unsubscribe from DailyVlogs *");
        vlogChannel.remove(user1);

        // When DailyVlogs posts, Alice doesn't get notified
        vlogChannel.publishPost("I just ate the best sushi of my life!");
        System.out.println("=======================================");
    }
}