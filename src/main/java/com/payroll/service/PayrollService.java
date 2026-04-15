package main.java.com.payroll.service;
import main.java.com.payroll.model.Employee;
import org.springframework.stereotype.Service;

@Service
public class PayrollService {

    public double calculateSalary(Employee emp) {
        double tax = emp.getBasicSalary() * 0.10; // 10% tax
        double pf = emp.getBasicSalary() * 0.05;  // 5% PF

        return emp.getBasicSalary() + emp.getBonus() - tax - pf;
    }
}