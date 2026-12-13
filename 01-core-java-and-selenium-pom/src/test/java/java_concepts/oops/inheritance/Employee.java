package java_concepts.oops.inheritance;

public class Employee {

    protected final String empId;
    protected  String name;
    protected double baseSalary;

    public Employee(String empId,String name,double baseSalary){
        if (empId == null || empId.isBlank()) {
            throw new IllegalArgumentException("Employee ID cannot be null or blank.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Employee name cannot be null or blank.");
        }
        if (baseSalary < 0) {
            throw new IllegalArgumentException("Base salary cannot be negative: " + baseSalary);
        }

        this.empId = empId;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public double calculateMonthlyPay(){
        return baseSalary;
    }

    public String getSummary(){
        return "ID: " + empId + " | Name: " + name + " | Pay: " + calculateMonthlyPay();
    }

}

class FullTimeEmployee extends Employee{
    private double bonus;
    public FullTimeEmployee(String empId,String name,double baseSalary,double bonus){
        super(empId, name, baseSalary);
        this.bonus = bonus;
    }

    @Override
    public double calculateMonthlyPay(){
        return baseSalary+bonus;
    }
}


class ContractEmployee extends Employee{
    private double hoursWorked;
    private double hourlyRate;

    ContractEmployee(String empId,String name,double hoursWorked,double hourlyRate){
        super(empId, name, 0.0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateMonthlyPay(){
        return (hoursWorked * hourlyRate);
    }
}
