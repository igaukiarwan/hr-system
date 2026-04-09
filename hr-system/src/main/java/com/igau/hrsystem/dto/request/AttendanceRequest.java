package com.igau.hrsystem.dto.request;

import com.igau.hrsystem.model.Attendance;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class AttendanceRequest {

    @NotNull(message = "Employee ID is required")
    private Long employeeId;

    @NotNull(message = "Attendance date is required")
    private LocalDate attendanceDate;

    private LocalTime checkIn;
    private LocalTime checkOut;

    @NotNull(message = "Status is required")
    private Attendance.AttendanceStatus status;

    private String notes;
}
