import java.util.ArrayList;

class Zoo {
    private ArrayList<Animal> animals = new ArrayList<>();
    private ArrayList<ZooEmployee> employees = new ArrayList<>();

    public void addAnimal(Animal animal) {
        animals.add(animal);
    }

    public void addEmployee(ZooEmployee employee) {
        employees.add(employee);
    }

    public void changeEmployeeExperience(int employeeId, int newLevel) {
        for(int i = 0; i < employees.size(); i++) {
            if(employees.get(i).getId() == employeeId) {
                int oldExperienceLevel = employees.get(i).getExperienceLevel();
                employees.get(i).setExperienceLevel(newLevel);
                System.out.printf("Updated experience level from %d to %d for employee %s with ID %d\n", oldExperienceLevel, newLevel, employees.get(i).getName(), employeeId);
                return;
            }
        }
        System.out.printf("Unable to find employee with ID %d!\n", employeeId);
    }
}