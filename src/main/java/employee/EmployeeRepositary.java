package employee;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EmployeeRepositary {

    private List<Employee> employeeList = new ArrayList<>();

    public void save(Employee employee) {
        employeeList.add(employee);
    }

    public List<Employee> findAll() {
        return employeeList;
    }

	public void addEmployee(Employee emp) {
		// TODO Auto-generated method stub
		
	}

	public List<Employee> getEmployees() {
		// TODO Auto-generated method stub
		return null;
	}
}
