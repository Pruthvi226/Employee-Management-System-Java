package Employee_System.employee;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Employee[] employees = new Employee[100];
        int count = 0;

        while (true) {
            System.out.println("\nEmployee Management System");
            System.out.println("1. Add Developer");
            System.out.println("2. Add Manager");
            System.out.println("3. Display All Employees");
            System.out.println("4. Find Employee with highest Salary");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch(choice){
                case 1:
                    // Add Developer
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();   
                    System.out.print("Enter Department: ");
                    String department = scanner.nextLine();
                    System.out.print("Enter Salary: ");
                    double salary = scanner.nextDouble();
                    scanner.nextLine(); // Consume newline
                    System.out.print("Enter Programming Language: ");
                    String programmingLanguage = scanner.nextLine();
                    employees[count++] = new Developer(name, department, salary, programmingLanguage);
                    break;
                case 2:
                    System.out.print("Enter Name: ");
                    name = scanner.nextLine();
                    System.out.print("Enter Department: ");
                    department = scanner.nextLine();
                    System.out.print("Enter Salary: ");
                    salary = scanner.nextDouble();
                    System.out.print("Enter Bonus: ");
                    double bonus = scanner.nextDouble();
                    scanner.nextLine(); // Consume newline
                    employees[count++] = new Manager(name, department, salary, bonus);
                    // Add Manager
                    break;  
                case 3:
                    // Display All Employees
                    for (int i = 0; i < count; i++) {
                        employees[i].DisplayInfo();
                        System.out.println("---------------------");
                    }
                    break;
                case 4:
                    // Find Employee with highest Salary with Name
                    if (count == 0) {
                        System.out.println("No employees available.");
                        break;
                    }
                    Employee highestPaid = employees[0];
                    for(int i=1; i<count; i++){
                        if(employees[i].getSalary() > highestPaid.getSalary()){
                            highestPaid = employees[i];
                        }
                    }
                    System.out.println("Employee with highest salary:");
                    highestPaid.DisplayInfo();
                    break;
                case 5:
                    System.out.println("Exiting...Goodbye!");
                    scanner.close();
                    // Exit
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}
