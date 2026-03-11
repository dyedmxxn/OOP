import java.time.Year;
import java.util.*;
import java.util.Comparator;

public class FormAnalytics {
    private ArrayList<Form> forms;

    public FormAnalytics(ArrayList<Form> forms) {
        this.forms = forms;
    }

    public ArrayList<Form> getArray() {
        return forms;
    }

    public int totalForms() {
        return forms.size();
    }

    public int countByYear(int year) {
        int count = 0;
        for(int i = 0; i < forms.size(); i++) {
            if (forms.get(i).getBirthYear() == year) {
                count++;
            }
        }
        return count;
    }

    public int averageAge() {
        int currentYear = Year.now().getValue();
        int count = forms.size();
        int sum = 0;
        for(int i = 0; i < count; i++) {
            sum += currentYear - forms.get(i).getBirthYear();
        }
        return Math.round(sum / (float) count);
    }

    public int averageSalary() {
        int count = forms.size();
        int sum = 0;
        for(int i = 0; i < count; i++) {
            sum += forms.get(i).getSalary();
        }
        return Math.round(sum / (float) count);
    }

    public HashMap<String, Integer> aboveAverage() {
        int avgMult10 = Math.round(averageSalary() * 1.1f);
        HashMap<String, Integer> people = new HashMap<>();
        for(int i = 0; i < forms.size(); i++) {
            if(forms.get(i).getSalary() >= avgMult10) {
                people.put(forms.get(i).getName(), forms.get(i).getSalary());
            }
        }
        people.forEach((name, salary) -> {
            System.out.printf("Name: %s | Salary: %d$\n", name, salary);
        });
        return people;
    }

    public int countMarried() {
        int count = 0;
        for(int i = 0; i < forms.size(); i++) {
            if(forms.get(i).isMarried()) {
                count++;
            }
        }
        return count;
    }

    public HashMap<String, Integer> topHobbies() {
        HashMap<String, Integer> top = new HashMap<>();
        HashMap<String, Integer> topUnsorted = new HashMap<>();
        ArrayList<Integer> wordCount = new ArrayList<>();

        for(int i = 0; i < forms.size(); i++) {
            topUnsorted.put(forms.get(i).getHobby(), countWord(forms.get(i).getHobby()));
            wordCount.add(countWord(forms.get(i).getHobby()));
        }

        ArrayList<Map.Entry<String, Integer>> pairs = new ArrayList<>(topUnsorted.entrySet());

        pairs.sort((entry1, entry2) -> Integer.compare(entry2.getValue(), entry1.getValue()));

        for(int i = 0; i < 3; i++) {
            System.out.printf("Hobby: %s | Count: %d\n", pairs.get(i).getKey(), pairs.get(i).getValue());
        }
//      ⢸⠉⠉⠉⠉⠉⠉⠉⠉⠉⠉⠉⠉⠉⡷⠀⠀
//      ⢸⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀ ⠀⠢⣀⠀⠀
//      ⢸⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡇ Are you winning son?
//      ⢸⠀⠀⠀⠀ ⠖⠒⠒⠒⢤⠀⠀⠀⠀⠀⡇⠀⠀
//      ⢸⠀⠀⣀⢤⣼⣀⡠⠤⠤⠼⠤⡄⠀⠀⡇⠀
//      ⢸⠀⠀⠑⡤⠤⡒⠒⠒⡊⠙⡏⠀⢀⠀⡇⠀
//      ⢸⠀⠀⠀⠇⠀⣀⣀⣀⣀⢀⠧⠟⠁⠀⡇
//      ⢸⠀⠀⠀⠸⣀⠀⠀⠈⢉⠟⠓⠀⠀⠀⠀
//      ⢸⠀⠀⠀⠀⠈⢱⡖⠋⠁⠀⠀⠀⠀⠀⠀⡇
//      ⢸⠀⠀⠀⠀⣠⢺⠧⢄⣀⠀⠀⣀⣀⠀⠀⡇
//      ⢸⠀⠀⠀⣠⠃⢸⠀⠀⠈⠉⡽⠿⠯⡆
//      ⢸⠀⠀⣰⠁⠀⢸⠀⠀⠀⠀⠉⠉⠉⠀⠀⡇
//      ⢸⠀⠀⠣⠀⠀⢸⢄⠀⠀⠀⠀⠀⠀⠀⠀⠀⡇⠀
//      ⢸⠀⠀⠀⠀⠀⢸⠀⢇⠀⠀⠀⠀⠀⠀⠀⠀⡇⠀
        return top;
    }

    private int countWord(String targetWord) {
        int count = 0;
        for(int i = 0; i < forms.size(); i++) {
            if(forms.get(i).getHobby().equalsIgnoreCase(targetWord)) {
                count++;
            }
        }
        return count;
    }

    public void sortByAge() {
        forms.sort((form1, form2) -> Integer.compare(form1.getBirthYear(), form2.getBirthYear()));
    }

    public void sortByName() {
        forms.sort((form1, form2) -> form1.getName().compareTo(form2.getName()));
    }
}
