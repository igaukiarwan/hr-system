package com.igau.hrsystem.service.impl;

import com.igau.hrsystem.dto.request.AttendanceRequest;
import com.igau.hrsystem.exception.BadRequestException;
import com.igau.hrsystem.exception.ResourceNotFoundException;
import com.igau.hrsystem.model.Attendance;
import com.igau.hrsystem.model.Employee;
import com.igau.hrsystem.repository.AttendanceRepository;
import com.igau.hrsystem.repository.EmployeeRepository;
import com.igau.hrsystem.service.AttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AttendanceServiceImpl implements AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final EmployeeRepository employeeRepository;

    @Override
    public Attendance recordAttendance(AttendanceRequest request) {
        Employee employee = employeeRepository.findById(request.getEmployeeId())
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        if (attendanceRepository.findByEmployeeIdAndAttendanceDate(
                request.getEmployeeId(), request.getAttendanceDate()).isPresent()) {
            throw new BadRequestException("Attendance already recorded for this date");
        }

        Double workHours = null;
        if (request.getCheckIn() != null && request.getCheckOut() != null) {
            workHours = (double) ChronoUnit.MINUTES.between(request.getCheckIn(), request.getCheckOut()) / 60;
        }

        return attendanceRepository.save(Attendance.builder()
                .employee(employee)
                .attendanceDate(request.getAttendanceDate())
                .checkIn(request.getCheckIn())
                .checkOut(request.getCheckOut())
                .status(request.getStatus())
                .notes(request.getNotes())
                .workHours(workHours)
                .build());
    }

    @Override
    public Attendance checkOut(Long employeeId, LocalDate date) {
        Attendance attendance = attendanceRepository.findByEmployeeIdAndAttendanceDate(employeeId, date)
                .orElseThrow(() -> new ResourceNotFoundException("No check-in record found for today"));

        if (attendance.getCheckOut() != null) {
            throw new BadRequestException("Already checked out for today");
        }

        LocalTime checkOut = LocalTime.now();
        attendance.setCheckOut(checkOut);

        if (attendance.getCheckIn() != null) {
            double hours = (double) ChronoUnit.MINUTES.between(attendance.getCheckIn(), checkOut) / 60;
            attendance.setWorkHours(hours);
        }

        return attendanceRepository.save(attendance);
    }

    @Override
    public Attendance getAttendanceById(Long id) {
        return attendanceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Attendance record not found"));
    }

    @Override
    public Page<Attendance> getAttendanceByEmployee(Long employeeId, Pageable pageable) {
        return attendanceRepository.findByEmployeeId(employeeId, pageable);
    }

    @Override
    public List<Attendance> getAttendanceReport(Long employeeId, LocalDate startDate, LocalDate endDate) {
        return attendanceRepository.findByEmployeeIdAndDateRange(employeeId, startDate, endDate);
    }

    @Override
    public Long countPresentDays(Long employeeId, LocalDate startDate, LocalDate endDate) {
        return attendanceRepository.countPresentDays(employeeId, startDate, endDate);
    }
}
