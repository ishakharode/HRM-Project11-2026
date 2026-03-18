package com.demo.Service.imp;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.Entity.Department;
import com.demo.Entity.Employee;
import com.demo.Exception.DuplicateRecordException;
import com.demo.Exception.InvalidOperationException;
import com.demo.Exception.ResourceNotFoundException;
import com.demo.Repository.DepartmentRepository;
import com.demo.Repository.EmployeeRepositoty;
import com.demo.Service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepositoty repository;

    @Autowired
    private DepartmentRepository demrepo;

    // CREATE EMPLOYEE
    @Override
    public Employee createEmployee(Employee employee) {

        // 1️⃣ Email duplicate check
        if (repository.existsByEmail(employee.getEmail())) {
            throw new DuplicateRecordException("Email already exists");
        }

        // 2️⃣ Salary validation
        if (employee.getSalary() <= 0) {
            throw new InvalidOperationException("Salary must be greater than 0");
        }

        // 3️⃣ Department check
        Department dept = demrepo.findById(employee.getDepartment().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));

        employee.setDepartment(dept);

        // 4️⃣ EMP Code generate
        employee.setEmpCode(generateEmpCode());

        // 5️⃣ Save employee
        return repository.save(employee);
    }

    // READ ALL EMPLOYEES
    @Override
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    // READ EMPLOYEE BY ID
    @Override
    public Employee getEmployeeById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
    }

    // UPDATE EMPLOYEE
    @Override
    public Employee updateEmployee(Long id, Employee employee) {

        Employee existing = getEmployeeById(id);

        existing.setFirstName(employee.getFirstName());
        existing.setLastName(employee.getLastName());
        existing.setEmail(employee.getEmail());
        existing.setPhone(employee.getPhone());
        existing.setSalary(employee.getSalary());
        existing.setStatus(employee.getStatus());
        existing.setRole(employee.getRole());

        // Department update
        Department dept = demrepo.findById(employee.getDepartment().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));
        existing.setDepartment(dept);

        return repository.save(existing);
    }

    // DELETE EMPLOYEE
    @Override
    public void deleteEmployee(Long id) {
        Employee emp = getEmployeeById(id);
        repository.delete(emp);
    }

    // 🔹 EMP CODE GENERATOR
    private String generateEmpCode() {
        Optional<Employee> lastEmp = repository.findTopByOrderByIdDesc();

        if (lastEmp.isPresent()) {
            Long lastId = lastEmp.get().getId();
            return "EMP" + (1000 + lastId + 1);
        } else {
            return "EMP1001";
        }
    }
}
