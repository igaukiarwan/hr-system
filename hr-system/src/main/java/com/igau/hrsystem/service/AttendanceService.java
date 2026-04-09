package com.igau.hrsystem.service;

import com.igau.hrsystem.dto.request.AttendanceRequest;
import com.igau.hrsystem.model.Attendance;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;

public interface AttendanceService {
    Attendance recordAttendance(AttendanceRequest request);
    Attendance checkOut(Long employeeId, LocalDate date);
    Attendance getAttendanceById(Long id);
    Page<Attendance> getAttendanceByEmployee(Long employeeId, Pageable pageable);
    List<Attendance> getAttendanceReport(Long employeeId, LocalDate startDate, LocalDate endDate);
    Long countPresentDays(Long employeeId, LocalDate startDate, LocalDate endDate);
}
