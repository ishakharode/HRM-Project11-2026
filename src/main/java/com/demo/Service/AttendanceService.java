package com.demo.Service;

import java.time.LocalDate;
import java.util.List;

import com.demo.Entity.Attendance;

public interface AttendanceService {
    Attendance checkIn(Long empId);
    Attendance checkOut(Long empId);
    List<Attendance> getByEmployee(Long empId);
    List<Attendance> getByDate(LocalDate date);
}
