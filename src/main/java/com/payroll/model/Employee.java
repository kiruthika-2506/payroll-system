package main.java.com.payroll.model;

public class Employee {
    private String name;
    private double basicSalary;
    private double bonus;

    public Employee(String name, double basicSalary, double bonus) {
        this.name = name;
        this.basicSalary = basicSalary;
        this.bonus = bonus;
    }

    public double getBasicSalary() { return basicSalary; }
    public double getBonus() { return bonus; }
}