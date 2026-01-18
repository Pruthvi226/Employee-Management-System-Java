package Employee_System.employee;

public class Manager extends Employee {
    private double bonus;
    public Manager(String name, String department, double salary, double bonus) {
        super(name, department, salary);
        this.bonus = bonus;
    }
    @Override
    public void DisplayInfo() {
        super.DisplayInfo();
        System.out.println("Bonus: $" + bonus);
    }
    @Override
    public double getSalary() {
        return super.getSalary() + bonus;
    }
    
}
