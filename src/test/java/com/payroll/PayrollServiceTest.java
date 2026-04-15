package test.java.com.payroll;
import main.java.com.payroll.model.Employee;
import main.java.com.payroll.service.PayrollService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PayrollServiceTest {

    @Test
    public void testSalaryCalculation() {
        PayrollService service = new PayrollService();

        Employee emp = new Employee("Kiruthika", 50000, 5000);

        double result = service.calculateSalary(emp);

        assertEquals(50000 + 5000 - 5000 - 2500, result);
    }
}