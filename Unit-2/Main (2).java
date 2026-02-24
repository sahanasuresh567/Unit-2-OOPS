import java.util.Scanner;
class Salary {
    private double basicPay;
    private double bonus;
    public Salary(double basicPay, double bonus) {
        this.basicPay = basicPay;
        this.bonus = bonus;
    }
    public double getBasicPay() {
        return basicPay;
    }
    public void setBasicPay(double basicPay) {
        this.basicPay = basicPay;
    }
    public double getBonus() {
        return bonus;
    }
    public void setBonus(double bonus) {
        this.bonus = bonus;
    }
    public double calculateTotalSalary() {
        return basicPay + bonus;
    }
    public String getSalaryDetails() {
        return "Basic Pay: " + basicPay + ", Bonus: " + bonus;
    }
}
abstract class Employee {
    protected String empName;
    protected int empId;
    public Employee(String empName, int empId) {
        this.empName = empName;
        this.empId = empId;
    }
    public abstract void displayDetails();
    public abstract double getSalary();
}
class PayrollEmployee extends Employee {
    private String department;
    private Salary salary;
    public PayrollEmployee(String empName, int empId, String department, double basic, double bonus) {
        super(empName, empId);
        this.department = department;
       this.salary = new Salary(basic, bonus);
    }
    public Salary getSalaryObject() {
        return salary;
    }
    @Override
    public void displayDetails() {
        System.out.println("Employee Name: " + empName);
        System.out.println("Employee ID: " + empId);
        System.out.println("Department: " + department);
        System.out.println(salary.getSalaryDetails());
        System.out.println("Total Salary: " + getSalary());
    }
    @Override
    public double getSalary() {
        return salary.calculateTotalSalary();
    }
}
public class EmployeePayrollSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Department: ");
        String dept = sc.nextLine();
        System.out.print("Enter Basic Pay: ");
        double basic = sc.nextDouble();
        System.out.print("Enter Bonus: ");
        double bonus = sc.nextDouble();
        Employee emp = new PayrollEmployee(name, id, dept, basic, bonus);
        System.out.println("\n--- EMPLOYEE PAYROLL DETAILS ---");
        emp.displayDetails();
    }
}
