package com.demo.Service.imp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.Entity.Department;
import com.demo.Repository.DepartmentRepository;
import com.demo.Service.DepartmenrServiceinterface;
@Service
public class DepartmentService implements DepartmenrServiceinterface {
	@Autowired
	private DepartmentRepository repo;

	public Department saveDepartment(Department department) {
		
		return repo.save(department);
	}

	public List<Department> getAllDepartments() {
		
		return repo.findAll();
	}

}
