package XMLConfiguration.Example1;


public class SalaryAccount {

    private double basicSalary;
    private double bonus;

    // Setter Injection
    public void setBasicSalary(double basicSalary) {
        this.basicSalary = basicSalary;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    public double calculateSalary() {
        return basicSalary + bonus;
    }
}