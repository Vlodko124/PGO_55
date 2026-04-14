public class Developer extends Employee {
    private String mainTechnology;
    private int experienceYears;

    public Developer(String employeeId, String firstName, String lastName,
                     double baseSalary, String mainTechnology, int experienceYears) {
        super(employeeId, firstName, lastName, baseSalary);
        this.mainTechnology = mainTechnology;
        this.experienceYears = experienceYears;
    }

    @Override
    public double calculateMonthlyCost() {
        return getBaseSalary() + (experienceYears * 500);
    }

    @Override
    public String introduceYourself() {
        return "Hi, I am " + getFirstName() + ", a " + mainTechnology +
                " developer with " + experienceYears + " years of experience.";
    }

    public void printTechnologies() {
        System.out.println("Main technology: " + mainTechnology);
    }
}