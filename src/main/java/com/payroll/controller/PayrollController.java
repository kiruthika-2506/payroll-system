package main.java.com.payroll.controller;
import main.java.com.payroll.model.Employee;
import main.java.com.payroll.service.PayrollService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payroll")
public class PayrollController {

    private final PayrollService service;

    public PayrollController(PayrollService service) {
        this.service = service;
    }

    @PostMapping("/calculate")
    public double calculate(@RequestBody Employee emp) {
        return service.calculateSalary(emp);
    }
}