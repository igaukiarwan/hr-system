package com.igau.hrsystem.service.impl;

import com.igau.hrsystem.dto.request.DepartmentRequest;
import com.igau.hrsystem.exception.BadRequestException;
import com.igau.hrsystem.exception.ResourceNotFoundException;
import com.igau.hrsystem.model.Department;
import com.igau.hrsystem.repository.DepartmentRepository;
import com.igau.hrsystem.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    @Override
    public Department createDepartment(DepartmentRequest request) {
        if (departmentRepository.existsByName(request.getName())) {
            throw new BadRequestException("Department already exists: " + request.getName());
        }
        return departmentRepository.save(Department.builder()
                .name(request.getName())
                .description(request.getDescription())
                .managerName(request.getManagerName())
                .build());
    }

    @Override
    public Department updateDepartment(Long id, DepartmentRequest request) {
        Department dept = getDepartmentById(id);
        dept.setName(request.getName());
        dept.setDescription(request.getDescription());
        dept.setManagerName(request.getManagerName());
        return departmentRepository.save(dept);
    }

    @Override
    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));
    }

    @Override
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    @Override
    public void deleteDepartment(Long id) {
        Department dept = getDepartmentById(id);
        dept.setActive(false);
        departmentRepository.save(dept);
    }
}
