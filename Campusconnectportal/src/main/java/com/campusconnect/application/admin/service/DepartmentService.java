package com.campusconnect.application.admin.service;

import com.campusconnect.application.admin.dto.DepartmentRequest;
import com.campusconnect.infrastructure.persistence.entity.Department;
import com.campusconnect.shared.api.ApiResponse;
import java.util.List;
import java.util.UUID;

public interface DepartmentService {

    ApiResponse<Department> create(DepartmentRequest request);

    ApiResponse<List<Department>> list();

    ApiResponse<Department> get(UUID id);
}
