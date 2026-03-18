package com.demo.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.Entity.Employee;

public interface EmployeeRepositoty extends JpaRepository<Employee ,Long> {
	boolean existsByEmail(String emails);

    Optional<Employee> findTopByOrderByIdDesc();

}
