package com.demo.Controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.demo.Entity.Attendance;
import com.demo.Service.AttendanceService;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;

    @PostMapping("/check-in/{empId}")
    public ResponseEntity<Attendance> checkIn(@PathVariable Long empId) {
        Attendance att = attendanceService.checkIn(empId);
        return new ResponseEntity<>(att, HttpStatus.CREATED);
    }

    @PostMapping("/check-out/{empId}")
    public ResponseEntity<Attendance> checkOut(@PathVariable Long empId) {
        Attendance att = attendanceService.checkOut(empId);
        return new ResponseEntity<>(att, HttpStatus.OK);
    }

    @GetMapping("/employee/{empId}")
    public ResponseEntity<List<Attendance>> getByEmployee(@PathVariable Long empId) {
        List<Attendance> list = attendanceService.getByEmployee(empId);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @GetMapping("/date/{date}")
    public ResponseEntity<List<Attendance>> getByDate(@PathVariable String date) {
        LocalDate d = LocalDate.parse(date);
        List<Attendance> list = attendanceService.getByDate(d);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }
}