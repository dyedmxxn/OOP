public class Form {
    private String name;
    private int birthYear;
    private String hobby;
    private boolean marriageStatus;
    private int salary;

    public Form(String name, int birthYear, String hobby, boolean marriageStatus, int salary) {
        this.name = name;
        this.birthYear = birthYear;
        this.hobby = hobby;
        this.marriageStatus = marriageStatus;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public void setBirthYear(int birthYear) {
        this.birthYear = birthYear;
    }

    public String getHobby() {
        return hobby;
    }

    public void setHobby(String hobby) {
        this.hobby = hobby;
    }

    public boolean isMarried() {
        return marriageStatus;
    }

    public void setMarriageStatus(boolean marriageStatus) {
        this.marriageStatus = marriageStatus;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public void aboutMyself() {
        String about = """
                ---------About Myself---------
                Name: %s
                Birth Year: %d
                Hobby: %s
                Marriage Status: %s
                Salary: %d$\n
                """;
        String married = isMarried() ? "Married" : "Not Married";
        System.out.printf(about, getName(), getBirthYear(), getHobby(), married, getSalary());
    }
}
