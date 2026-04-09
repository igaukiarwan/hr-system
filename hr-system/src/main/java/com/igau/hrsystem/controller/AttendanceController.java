package com.igau.hrsystem.controller;

import com.igau.hrsystem.dto.request.AttendanceRequest;
import com.igau.hrsystem.dto.response.ApiResponse;
import com.igau.hrsystem.model.Attendance;
import com.igau.hrsystem.service.AttendanceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/attendances")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Attendance", description = "Attendance tracking endpoints")
public class AttendanceController {

    private final AttendanceService attendanceService;

    @PostMapping
    @Operation(summary = "Record employee attendance / check-in")
    public ResponseEntity<ApiResponse<Attendance>> recordAttendance(
            @Valid @RequestBody AttendanceRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Attendance recorded successfully",
                        attendanceService.recordAttendance(request)));
    }

    @PatchMapping("/checkout")
    @Operation(summary = "Check-out for today")
    public ResponseEntity<ApiResponse<Attendance>> checkOut(
            @RequestParam Long employeeId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(ApiResponse.success("Check-out recorded successfully",
                attendanceService.checkOut(employeeId, date)));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get attendance by ID")
    public ResponseEntity<ApiResponse<Attendance>> getAttendanceById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(attendanceService.getAttendanceById(id)));
    }

    @GetMapping("/employee/{employeeId}")
    @Operation(summary = "Get attendance history by employee")
    public ResponseEntity<ApiResponse<Page<Attendance>>> getByEmployee(
            @PathVariable Long employeeId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("attendanceDate").descending());
        return ResponseEntity.ok(ApiResponse.success(
                attendanceService.getAttendanceByEmployee(employeeId, pageable)));
    }

    @GetMapping("/report")
    @Operation(summary = "Get attendance report for date range")
    public ResponseEntity<ApiResponse<List<Attendance>>> getReport(
            @RequestParam Long employeeId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ResponseEntity.ok(ApiResponse.success(
                attendanceService.getAttendanceReport(employeeId, startDate, endDate)));
    }

    @GetMapping("/summary")
    @Operation(summary = "Count present days in date range")
    public ResponseEntity<ApiResponse<Long>> getPresentDays(
            @RequestParam Long employeeId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return ResponseEntity.ok(ApiResponse.success(
                attendanceService.countPresentDays(employeeId, startDate, endDate)));
    }
}
