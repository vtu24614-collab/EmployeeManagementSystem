package employee;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Employeeservice {

    @Autowired
    private EmployeeRepositary repository;

    public void addEmployee(Employee emp) {
        repository.save(emp);   // ✅ correct method
    }

    public List<Employee> listEmployees() {
        return repository.findAll();   // ✅ correct method
    }
}
