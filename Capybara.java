public class Capybara extends Animal {

    public Capybara(String name, int age, double weight, int hungerLevel, String location) {
        super(name, DietType.HERBIVORE, age, weight, hungerLevel, location);
    }

    @Override
    public void makeSound() {
        //https://www.youtube.com/watch?v=s9oQRKsROF8
        String text = """
                Okay, I pull up, hop out at the after party
                You and all your friends, yeah, they love to get naughty
                Sippin' on that Henn', I know you love that Bacardi (Sonny Digital)
                1942, I take you back in that 'Rari
                """;
        System.out.println(text);
    }

    @Override
    public void move() {
        System.out.printf("%s waddles around and occasionally goes for a relaxing swim.\n", getName());
    }
}