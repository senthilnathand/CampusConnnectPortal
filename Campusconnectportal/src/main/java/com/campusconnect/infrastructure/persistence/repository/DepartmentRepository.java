package com.campusconnect.infrastructure.persistence.repository;

import com.campusconnect.infrastructure.persistence.entity.Department;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, UUID> {
}
