package com.demo.Service;

import java.util.List;

import com.demo.Entity.LeaveRequest;

public interface LeaveService {
	LeaveRequest createLeave(LeaveRequest leaveRequest);

    List<LeaveRequest> getAllLeaves();

    List<LeaveRequest> getLeavesByEmployee(Long empId);

    LeaveRequest approveLeave(Long id);

    LeaveRequest rejectLeave(Long id);

}
