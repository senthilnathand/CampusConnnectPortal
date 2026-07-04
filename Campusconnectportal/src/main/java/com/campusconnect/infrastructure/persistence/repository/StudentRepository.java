package com.campusconnect.infrastructure.persistence.repository;

import com.campusconnect.infrastructure.persistence.entity.Student;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, UUID> {

    Optional<Student> findByUserUsername(String username);
}
