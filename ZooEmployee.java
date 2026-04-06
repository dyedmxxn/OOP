class ZooEmployee {
    private int id;
    private String name;
    private int experienceLevel; // 1 to 4
    private String activityType;

    public ZooEmployee(int id, String name, int experienceLevel, String activityType) {
        this.id = id;
        this.name = name;
        setExperienceLevel(experienceLevel);
        this.activityType = activityType;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getExperienceLevel() {
        return experienceLevel;
    }

    public void setExperienceLevel(int experienceLevel) {
        if(experienceLevel > 0 && experienceLevel < 5) {
            this.experienceLevel = experienceLevel;
        }
        else {
            System.out.printf("Cannot set experience level to %d, as it has to be within the 1 to 4 range!\n", experienceLevel);
        }
    }

    public String getActivityType() {
        return activityType;
    }

    public void setActivityType(String activityType) {
        this.activityType = activityType;
    }

    public void tellAboutAnimal(Animal animal) {
        animal.getInfo();
    }
}