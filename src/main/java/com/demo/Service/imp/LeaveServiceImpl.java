package com.demo.Service.imp;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.Entity.Employee;
import com.demo.Entity.LeaveRequest;
import com.demo.Exception.InvalidOperationException;
import com.demo.Exception.ResourceNotFoundException;
import com.demo.Repository.EmployeeRepositoty;
import com.demo.Repository.LeaveRepository;
import com.demo.Service.LeaveService;
import com.demo.enums.LeaveStatus;

@Service
	public class LeaveServiceImpl implements LeaveService {

	    @Autowired
	    private LeaveRepository leaveRepository;

	    @Autowired
	    private EmployeeRepositoty employeeRepository;

	    // CREATE LEAVE
	    @Override
	    public LeaveRequest createLeave(LeaveRequest leaveRequest) {

	        // ✅ Employee exists check
	        Employee emp = employeeRepository.findById(
	                leaveRequest.getEmployee().getId()
	        ).orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

	        // ✅ Date validation
	        if (leaveRequest.getEndDate().isBefore(leaveRequest.getStartDate())) {
	            throw new InvalidOperationException("End date must be after start date");
	        }

	        leaveRequest.setEmployee(emp);
	        leaveRequest.setStatus(LeaveStatus.PENDING);

	        return leaveRepository.save(leaveRequest);
	    }

	    // GET ALL LEAVES
	    @Override
	    public List<LeaveRequest> getAllLeaves() {
	        return leaveRepository.findAll();
	    }

	    // GET LEAVES BY EMPLOYEE
	    @Override
	    public List<LeaveRequest> getLeavesByEmployee(Long empId) {

	        if (!employeeRepository.existsById(empId)) {
	            throw new ResourceNotFoundException("Employee not found");
	        }

	        return leaveRepository.findByEmployeeId(empId);
	    }

	    // APPROVE LEAVE (HR / ADMIN)
	    @Override
	    public LeaveRequest approveLeave(Long id) {

	        LeaveRequest leave = leaveRepository.findById(id)
	                .orElseThrow(() -> new ResourceNotFoundException("Leave not found"));

	        leave.setStatus(LeaveStatus.APPROVED);
	        return leaveRepository.save(leave);
	    }

	    // REJECT LEAVE (HR / ADMIN)
	    @Override
	    public LeaveRequest rejectLeave(Long id) {

	        LeaveRequest leave = leaveRepository.findById(id)
	                .orElseThrow(() -> new ResourceNotFoundException("Leave not found"));

	        leave.setStatus(LeaveStatus.REJECTED);
	        return leaveRepository.save(leave);
	    }
	}



