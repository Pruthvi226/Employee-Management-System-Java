package Employee_System.employee;
public class Developer extends Employee {
    private String programmingLanguage;
    public Developer(String name, String department, double salary, String programmingLanguage) {
        super(name, department, salary);
        this.programmingLanguage = programmingLanguage;
    }
    @Override
    public void DisplayInfo() {
        super.DisplayInfo();
        System.out.println("Programming Language: " + programmingLanguage);
    }
}
