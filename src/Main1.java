import java.util.*;

public class Main1 {
    static void main(String[] args) {
        Random rnd = new Random();
        int count = rnd.nextInt(7, 11);
        ArrayList<String> names = new ArrayList<>(List.of("John", "Bethany", "Sam", "Vovp", "Christina", "James", "Emilia"));
        ArrayList<String> hobbies = new ArrayList<>(List.of("Soccer", "Gym", "Video Editing", "Coding", "Physics", "Reading", "Gaming"));
        ArrayList<Form> forms = new ArrayList<>();
        for(int i = 0; i < count; i++) {
            Form form = new Form(names.get(rnd.nextInt(0, 7)), rnd.nextInt(1970, 2008), hobbies.get(rnd.nextInt(0, 7)), rnd.nextBoolean(), rnd.nextInt(500, 10001));
            forms.add(form);
        }

        for(int i = 0; i < count; i++) {
            forms.get(i).aboutMyself();
        }

        FormAnalytics analytics = new FormAnalytics(forms);
        //General information
        System.out.println("---------Analytics---------");
        System.out.printf("Total forms: %d\n", analytics.totalForms());
        System.out.printf("People born in specific year(%d): %d\n", forms.get(rnd.nextInt(0, 7)).getBirthYear(), analytics.countByYear(forms.get(rnd.nextInt(0, 7)).getBirthYear()));
        System.out.printf("Average age: %d y.o.\n", analytics.averageAge());
        System.out.printf("Average salary: %d$\n", analytics.averageSalary());
        System.out.printf("Married people: %d\n", analytics.countMarried());
        System.out.printf("\n");

        //People whose salary is 10%(or more) higher than average salary
        System.out.println("Paid above average: ");
        HashMap<String, Integer> aboveAverage = analytics.aboveAverage();
        System.out.printf("\n");

        //Most popular hobbies
        System.out.println("Top 3 most popular hobbies: ");
        HashMap<String, Integer> top = analytics.topHobbies();
        System.out.printf("\n");

        //Sort by age
        analytics.sortByAge();
        System.out.print("By Age(Year): ");
        //This is a printing loop that just goes from the first element to the last printing birth year
        //Considering that the output is sorted, it proves that the method .sortByAge() actually works
        for(int i = 0; i < count; i++) {
            System.out.printf("%d ", forms.get(i).getBirthYear());
        }
        System.out.printf("\n");

        //Sort by name
        analytics.sortByName();
        System.out.print("By Name: ");
        //This is a printing loop that just goes from the first element to the last printing name
        //Considering that the output is sorted, it proves that the method .sortByName() actually works
        for(int i = 0; i < count; i++) {
            System.out.printf("%s ", forms.get(i).getName());
        }
        System.out.printf("\n");
    }
}