package com.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.Entity.LeaveRequest;

public interface LeaveRepository extends JpaRepository<LeaveRequest, Long> {

    List<LeaveRequest> findByEmployeeId(Long empId);
}
