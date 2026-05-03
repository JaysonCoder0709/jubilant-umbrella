import java.util.Scannerl

public class EmployeeSalaryMain {

    public static Employee getEmployeeDetails() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter ID: ");
        int id = scanner.nextInt();

        System.out.println("Enter name: ");
        String name = scanner.next();

        System.out.println("Enter Salary: ");
        double salary = scanner.nextDouble();

        Employee employee = new Employee();
        employee.setEmployee(id);
        employee.setEmployeeName(name);
        employee.setSalary(salary);

        return employee;
    }

    public static int getPFPercentage() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter PF percentage: ");
        return scanner.nextInt();
    }
    
    public static void main(String[] args) {
        Employee employee = getEmployeeDetails();
        int pf = getPFPercentage();

        employee.calculateNetSalary(pf);

        System.out.println("ID: " + employee.getEmployee());
        System.out.println("Name: " + employee.getEmployeeName());
        System.out.println("Salary: "+ employee.getSalary());
        System.out.println("Net Salary: " + employee.getNetSalary());
    }
}

class Employee {
    private int id;
    private String name;
    private double salary;
    private double netSalary;

    public int getEmployeeId() {
        return id;
    }

    public void setEmployeeId(int id) {
        this.id = id;
    }

    public String getEmployeeName() {
        return name;
    }

    public void setEmployeeName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getNetSalary() {
        return netSalary;
    }

    public void calculateNetSalary(int PFPercentage) {
        double pfAmount = (salary * pfPercentage) / 100;
        this.netSalary = salary - pfAmount;
    }
}