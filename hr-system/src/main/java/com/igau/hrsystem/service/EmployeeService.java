package com.igau.hrsystem.service;

import com.igau.hrsystem.dto.request.EmployeeRequest;
import com.igau.hrsystem.model.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface EmployeeService {
    Employee createEmployee(EmployeeRequest request);
    Employee updateEmployee(Long id, EmployeeRequest request);
    Employee getEmployeeById(Long id);
    Page<Employee> getAllEmployees(Pageable pageable);
    Page<Employee> getEmployeesByDepartment(Long departmentId, Pageable pageable);
    Page<Employee> searchEmployees(String keyword, Pageable pageable);
    Employee updateStatus(Long id, Employee.EmploymentStatus status);
    void deleteEmployee(Long id);
}
