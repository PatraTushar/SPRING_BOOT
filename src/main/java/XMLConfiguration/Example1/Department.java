package XMLConfiguration.Example1;


public class Department {

    private String departmentName;

    // Setter Injection
    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public void displayDepartment() {
        System.out.println("Department: " + departmentName);
    }
}