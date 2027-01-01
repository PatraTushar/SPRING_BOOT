package XMLConfiguration.Example1;


public class Employee {

    private int employeeId;
    private String employeeName;

    private Department department;
    private SalaryAccount salaryAccount;

    // Constructor Injection
    public Employee(int employeeId, String employeeName) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
    }

    // Setter Injection: Department dependency
    public void setDepartment(Department department) {
        this.department = department;
    }

    // Setter Injection: SalaryAccount dependency
    public void setSalaryAccount(SalaryAccount salaryAccount) {
        this.salaryAccount = salaryAccount;
    }

    // Bean initialization method
    public void init() {
        System.out.println("Employee bean initialized");
    }

    public void displayEmployee() {

        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);

        department.displayDepartment();

        System.out.println(
                "Monthly Salary: " + salaryAccount.calculateSalary()
        );
    }

    // Bean destruction method
    public void destroy() {
        System.out.println("Employee bean destroyed");
    }
}