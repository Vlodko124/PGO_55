public class Tester extends Employee {
    private boolean automationTester;
    private int scenarioCount;

    public Tester(String employeeId, String firstName, String lastName,
                  double baseSalary, boolean automationTester, int scenarioCount) {
        super(employeeId, firstName, lastName, baseSalary);
        this.automationTester = automationTester;
        this.scenarioCount = scenarioCount;
    }

    public boolean isAutomationTester() {
        return automationTester;
    }

    public int getScenarioCount() {
        return scenarioCount;
    }

    @Override
    public double calculateMonthlyCost() {
        double bonus = scenarioCount * 15;
        if (automationTester) {
            bonus += 1000;
        }
        return getBaseSalary() + bonus;
    }

    @Override
    public String introduceYourself() {
        return "Hi, I am " + getFirstName() + " " + getLastName() +
                (automationTester ? ", an automation tester" : ", a manual tester") +
                ". I handle " + scenarioCount + " test scenarios.";
    }

    public void runTestingReport() {
        System.out.println("Testing report: " + scenarioCount +
                " scenarios executed. Type: " +
                (automationTester ? "Automation" : "Manual"));
    }
}