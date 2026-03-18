package com.demo.Controller;

	import java.util.List;

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.web.bind.annotation.*;

	import com.demo.Entity.LeaveRequest;
	import com.demo.Service.LeaveService;

	@RestController
	@RequestMapping("/api/leaves")
	public class LeaveController {

	    @Autowired
	    private LeaveService leaveService;

	    // 1️⃣ Apply Leave (Employee request)
	    @PostMapping
	    public LeaveRequest applyLeave(@RequestBody LeaveRequest leaveRequest) {
	        return leaveService.createLeave(leaveRequest);
	    }

	    // 2️⃣ Get All Leaves
	    @GetMapping
	    public List<LeaveRequest> getAllLeaves() {
	        return leaveService.getAllLeaves();
	    }

	    // 3️⃣ Get Leaves by Employee ID
	    @GetMapping("/employee/{empId}")
	    public List<LeaveRequest> getLeavesByEmployee(@PathVariable Long empId) {
	        return leaveService.getLeavesByEmployee(empId);
	    }

	    // 4️⃣ Approve Leave (HR/Admin)
	    @PutMapping("/{id}/approve")
	    public LeaveRequest approveLeave(@PathVariable Long id) {
	        return leaveService.approveLeave(id);
	    }

	    // 5️⃣ Reject Leave (HR/Admin)
	    @PutMapping("/{id}/reject")
	    public LeaveRequest rejectLeave(@PathVariable Long id) {
	        return leaveService.rejectLeave(id);
	    }
	}



