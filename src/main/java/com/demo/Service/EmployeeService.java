package com.demo.Service;

import java.util.List;

import com.demo.Entity.Employee;

public interface EmployeeService {
	
	 Employee createEmployee(Employee employee);

	    List<Employee> getAllEmployees();

	    Employee getEmployeeById(Long id);

	    Employee updateEmployee(Long id, Employee employee);

	    void deleteEmployee(Long id);
}
