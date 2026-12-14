package java_concepts.programs.q6;

import java.util.List;

public class Employee {
    private String name,department;
    private double salary;
    private List<String> skills;

    public Employee(String name, String department, double salary, List<String> skills) {
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.skills = skills;
    }

    public double getSalary() {
        return salary;
    }

    public List<String> getSkills() {
        return skills;
    }

    public String getDepartment() {
        return department;
    }

    public String getName() {
        return name;
    }


}
