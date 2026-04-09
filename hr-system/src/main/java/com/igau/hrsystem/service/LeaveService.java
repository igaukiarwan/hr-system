package com.igau.hrsystem.service;

import com.igau.hrsystem.dto.request.LeaveRequestDto;
import com.igau.hrsystem.model.LeaveRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface LeaveService {
    LeaveRequest createLeaveRequest(Long employeeId, LeaveRequestDto request);
    LeaveRequest approveLeave(Long id, String approvedBy);
    LeaveRequest rejectLeave(Long id, String rejectedBy, String reason);
    LeaveRequest cancelLeave(Long id, Long employeeId);
    LeaveRequest getLeaveById(Long id);
    Page<LeaveRequest> getLeavesByEmployee(Long employeeId, Pageable pageable);
    Page<LeaveRequest> getAllLeaves(Pageable pageable);
}
