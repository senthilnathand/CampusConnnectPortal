package com.campusconnect.application.admin.service;

import com.campusconnect.application.admin.dto.DepartmentRequest;
import com.campusconnect.infrastructure.persistence.entity.Department;
import com.campusconnect.infrastructure.persistence.repository.DepartmentRepository;
import com.campusconnect.shared.api.ApiResponse;
import com.campusconnect.shared.exception.BusinessException;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    @Override
    @Transactional
    public ApiResponse<Department> create(DepartmentRequest request) {
        Department department = new Department();
        department.setName(request.getName());
        department.setCode(request.getCode());
        department.setDescription(request.getDescription());
        return ApiResponse.created("Department created successfully", departmentRepository.save(department));
    }

    @Override
    @Transactional(readOnly = true)
    public ApiResponse<List<Department>> list() {
        return ApiResponse.success("Departments fetched successfully", departmentRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public ApiResponse<Department> get(UUID id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Department not found"));
        return ApiResponse.success("Department fetched successfully", department);
    }
}
