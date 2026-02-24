import java.util.*;
abstract class SalaryCalculator {
    abstract double calculateSalary();
}
class FullTimeSalary extends SalaryCalculator {
    private double basicPay;
    public FullTimeSalary(double basicPay) {
        this.basicPay = basicPay;
    }
    public double calculateSalary() {
        return basicPay + 5000;   
    }
}
class PartTimeSalary extends SalaryCalculator {
    private double hours;
    private double rate;
    public PartTimeSalary(double hours, double rate) {
        this.hours = hours;
        this.rate = rate;
    }
    public double calculateSalary() {
        return hours * rate;
    }
}
class Department {
    private String deptName;
    public Department(String deptName) {
        this.deptName = deptName;
    }
    public String getDeptName() {
        return deptName;
    }
}
class Employee {
    private int empId;
    private String name;
    private String position;
    private Department department;
    private SalaryCalculator calculator;
    public Employee(int empId, String name, String position,
                    Department department, SalaryCalculator calculator) {
        this.empId = empId;
        this.name = name;
        this.position = position;
        this.department = department;
        this.calculator = calculator;
    }
    public int getEmpId() {
        return empId;
    }
    public String getName() {
        return name;
    }
    public String getPosition() {
        return position;
    }
    public double getSalary() {
        return calculator.calculateSalary();
    }
    public void showEmployeeDetails() {
        System.out.println("\nEmployee ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Position: " + position);
        System.out.println("Department: " + department.getDeptName());
        System.out.println("Salary: " + getSalary());
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("======================================================");
        System.out.println("            EMPLOYEE MANAGEMENT SYSTEM            ");
        System.out.println("======================================================");
        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();
        sc.nextLine();
        Employee[] employees = new Employee[n];
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Employee " + (i + 1));
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Position: ");
            String position = sc.nextLine();
            System.out.print("Enter Department Name: ");
            String dept = sc.nextLine();
            Department department = new Department(dept);
            System.out.print("Enter Employee Type (1-FullTime, 2-PartTime): ");
            int type = sc.nextInt();
            SalaryCalculator calculator;
            if (type == 1) {
                System.out.print("Enter Basic Pay: ");
                double basicPay = sc.nextDouble();
                calculator = new FullTimeSalary(basicPay);
            } else {
                System.out.print("Enter Working Hours: ");
                double hours = sc.nextDouble();
                System.out.print("Enter Rate per Hour: ");
                double rate = sc.nextDouble();
                calculator = new PartTimeSalary(hours, rate);
            }
            employees[i] = new Employee(id, name, position, department, calculator);
            sc.nextLine();
        }
        System.out.println("\n===== EMPLOYEE DETAILS =====");
        for (int i = 0; i < n; i++) {
            employees[i].showEmployeeDetails();
            System.out.println("--------------------");
        }
    }
}
