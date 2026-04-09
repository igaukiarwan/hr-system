package com.igau.hrsystem.controller;

import com.igau.hrsystem.dto.request.LeaveRequestDto;
import com.igau.hrsystem.dto.response.ApiResponse;
import com.igau.hrsystem.model.LeaveRequest;
import com.igau.hrsystem.service.LeaveService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/leaves")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "Leave Requests", description = "Leave request management endpoints")
public class LeaveController {

    private final LeaveService leaveService;

    @PostMapping("/employee/{employeeId}")
    @Operation(summary = "Submit a leave request")
    public ResponseEntity<ApiResponse<LeaveRequest>> createLeave(
            @PathVariable Long employeeId,
            @Valid @RequestBody LeaveRequestDto request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Leave request submitted successfully",
                        leaveService.createLeaveRequest(employeeId, request)));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get leave request by ID")
    public ResponseEntity<ApiResponse<LeaveRequest>> getLeaveById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(leaveService.getLeaveById(id)));
    }

    @GetMapping("/employee/{employeeId}")
    @Operation(summary = "Get leave requests by employee")
    public ResponseEntity<ApiResponse<Page<LeaveRequest>>> getLeavesByEmployee(
            @PathVariable Long employeeId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return ResponseEntity.ok(ApiResponse.success(
                leaveService.getLeavesByEmployee(employeeId, pageable)));
    }

    @GetMapping
    @Operation(summary = "Get all leave requests (HR/Admin)")
    public ResponseEntity<ApiResponse<Page<LeaveRequest>>> getAllLeaves(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return ResponseEntity.ok(ApiResponse.success(leaveService.getAllLeaves(pageable)));
    }

    @PatchMapping("/{id}/approve")
    @Operation(summary = "Approve a leave request (HR/Admin)")
    public ResponseEntity<ApiResponse<LeaveRequest>> approveLeave(
            @PathVariable Long id,
            Authentication authentication) {
        return ResponseEntity.ok(ApiResponse.success("Leave request approved",
                leaveService.approveLeave(id, authentication.getName())));
    }

    @PatchMapping("/{id}/reject")
    @Operation(summary = "Reject a leave request (HR/Admin)")
    public ResponseEntity<ApiResponse<LeaveRequest>> rejectLeave(
            @PathVariable Long id,
            @RequestParam String reason,
            Authentication authentication) {
        return ResponseEntity.ok(ApiResponse.success("Leave request rejected",
                leaveService.rejectLeave(id, authentication.getName(), reason)));
    }

    @PatchMapping("/{id}/cancel")
    @Operation(summary = "Cancel a leave request (Employee)")
    public ResponseEntity<ApiResponse<LeaveRequest>> cancelLeave(
            @PathVariable Long id,
            @RequestParam Long employeeId) {
        return ResponseEntity.ok(ApiResponse.success("Leave request cancelled",
                leaveService.cancelLeave(id, employeeId)));
    }
}
