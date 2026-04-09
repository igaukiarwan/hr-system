package com.igau.hrsystem.service;

import com.igau.hrsystem.dto.request.DepartmentRequest;
import com.igau.hrsystem.model.Department;
import java.util.List;

public interface DepartmentService {
    Department createDepartment(DepartmentRequest request);
    Department updateDepartment(Long id, DepartmentRequest request);
    Department getDepartmentById(Long id);
    List<Department> getAllDepartments();
    void deleteDepartment(Long id);
}
