import java.util.ArrayList;

public class ProjectTeam {
    private String projectName;
    private ArrayList<Employee> employees;

    public ProjectTeam(String projectName) {
        this.projectName = projectName;
        this.employees = new ArrayList<>();
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void printTeamMembers() {
        System.out.println("Project: " + projectName);
        for (Employee e : employees) {
            System.out.println(e.toString());
        }
    }

    public double calculateTotalCost() {
        double total = 0;
        for (Employee e : employees) {
            total += e.calculateMonthlyCost(); // polymorphic call
        }
        return total;
    }

    public Employee findById(String employeeId) {
        for (Employee e : employees) {
            if (e.getEmployeeId().equals(employeeId)) {
                return e;
            }
        }
        return null;
    }

    public void printDevelopers() {
        System.out.println("Developers in team:");
        for (Employee e : employees) {
            if (e instanceof Developer) {
                System.out.println(e);
            }
        }
    }

    public void printAutomationTesters() {
        System.out.println("Automation testers in team:");
        for (Employee e : employees) {
            if (e instanceof Tester) {
                Tester tester = (Tester) e; // safe cast
                if (tester.isAutomationTester()) {
                    System.out.println(tester);
                }
            }
        }
    }
}