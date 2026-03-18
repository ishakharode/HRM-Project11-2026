package com.demo.Service.imp;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.Entity.Attendance;
import com.demo.Entity.Employee;
import com.demo.Exception.InvalidOperationException;
import com.demo.Exception.ResourceNotFoundException;
import com.demo.Repository.AttendanceRepository;
import com.demo.Repository.EmployeeRepositoty;
import com.demo.Service.AttendanceService;

@Service
public class AttendanceServiceImpl implements AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepo;

    @Autowired
    private EmployeeRepositoty employeeRepo;

    // Check-in
    @Override
    public Attendance checkIn(Long empId) {
        Employee emp = employeeRepo.findById(empId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        LocalDate today = LocalDate.now();

        boolean exists = attendanceRepo.findByEmployeeId(empId).stream()
                .anyMatch(a -> a.getDate().equals(today));

        if (exists) {
            throw new InvalidOperationException("Already checked in today");
        }

        Attendance att = new Attendance();
        att.setEmployee(emp);
        att.setDate(today);
        att.setCheckIn(LocalTime.now());
        att.setStatus("PRESENT");

        return attendanceRepo.save(att);
    }

    // Check-out
    @Override
    public Attendance checkOut(Long empId) {
        Employee emp = employeeRepo.findById(empId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        LocalDate today = LocalDate.now();

        Attendance att = attendanceRepo.findByEmployeeId(empId).stream()
                .filter(a -> a.getDate().equals(today))
                .findFirst()
                .orElseThrow(() -> new InvalidOperationException("Check-in not done yet"));

        att.setCheckOut(LocalTime.now());

        return attendanceRepo.save(att);
    }

    // Get attendance by employee
    @Override
    public List<Attendance> getByEmployee(Long empId) {
        return attendanceRepo.findByEmployeeId(empId);
    }

    // Get attendance by date
    @Override
    public List<Attendance> getByDate(LocalDate date) {
        return attendanceRepo.findByDate(date);
    }
}
