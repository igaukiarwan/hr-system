package com.igau.hrsystem.service.impl;

import com.igau.hrsystem.dto.request.LeaveRequestDto;
import com.igau.hrsystem.exception.BadRequestException;
import com.igau.hrsystem.exception.ResourceNotFoundException;
import com.igau.hrsystem.model.Employee;
import com.igau.hrsystem.model.LeaveRequest;
import com.igau.hrsystem.repository.EmployeeRepository;
import com.igau.hrsystem.repository.LeaveRequestRepository;
import com.igau.hrsystem.service.LeaveService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Service
@RequiredArgsConstructor
public class LeaveServiceImpl implements LeaveService {

    private final LeaveRequestRepository leaveRequestRepository;
    private final EmployeeRepository employeeRepository;

    @Override
    public LeaveRequest createLeaveRequest(Long employeeId, LeaveRequestDto request) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        if (request.getEndDate().isBefore(request.getStartDate())) {
            throw new BadRequestException("End date cannot be before start date");
        }

        if (leaveRequestRepository.hasOverlappingLeave(employeeId, request.getStartDate(), request.getEndDate())) {
            throw new BadRequestException("Employee already has approved leave in this period");
        }

        int totalDays = (int) ChronoUnit.DAYS.between(request.getStartDate(), request.getEndDate()) + 1;

        return leaveRequestRepository.save(LeaveRequest.builder()
                .employee(employee)
                .leaveType(request.getLeaveType())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .totalDays(totalDays)
                .reason(request.getReason())
                .build());
    }

    @Override
    public LeaveRequest approveLeave(Long id, String approvedBy) {
        LeaveRequest leave = getLeaveById(id);
        if (leave.getStatus() != LeaveRequest.LeaveStatus.PENDING) {
            throw new BadRequestException("Only PENDING leave requests can be approved");
        }
        leave.setStatus(LeaveRequest.LeaveStatus.APPROVED);
        leave.setApprovedBy(approvedBy);
        leave.setApprovedAt(LocalDateTime.now());
        return leaveRequestRepository.save(leave);
    }

    @Override
    public LeaveRequest rejectLeave(Long id, String rejectedBy, String reason) {
        LeaveRequest leave = getLeaveById(id);
        if (leave.getStatus() != LeaveRequest.LeaveStatus.PENDING) {
            throw new BadRequestException("Only PENDING leave requests can be rejected");
        }
        leave.setStatus(LeaveRequest.LeaveStatus.REJECTED);
        leave.setApprovedBy(rejectedBy);
        leave.setRejectionReason(reason);
        return leaveRequestRepository.save(leave);
    }

    @Override
    public LeaveRequest cancelLeave(Long id, Long employeeId) {
        LeaveRequest leave = getLeaveById(id);
        if (!leave.getEmployee().getId().equals(employeeId)) {
            throw new BadRequestException("You are not authorized to cancel this leave request");
        }
        if (leave.getStatus() != LeaveRequest.LeaveStatus.PENDING) {
            throw new BadRequestException("Only PENDING leave requests can be cancelled");
        }
        leave.setStatus(LeaveRequest.LeaveStatus.CANCELLED);
        return leaveRequestRepository.save(leave);
    }

    @Override
    public LeaveRequest getLeaveById(Long id) {
        return leaveRequestRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Leave request not found with id: " + id));
    }

    @Override
    public Page<LeaveRequest> getLeavesByEmployee(Long employeeId, Pageable pageable) {
        return leaveRequestRepository.findByEmployeeId(employeeId, pageable);
    }

    @Override
    public Page<LeaveRequest> getAllLeaves(Pageable pageable) {
        return leaveRequestRepository.findAll(pageable);
    }
}
