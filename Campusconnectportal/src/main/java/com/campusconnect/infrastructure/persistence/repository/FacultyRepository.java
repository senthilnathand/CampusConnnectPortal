package com.campusconnect.infrastructure.persistence.repository;

import com.campusconnect.infrastructure.persistence.entity.Faculty;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FacultyRepository extends JpaRepository<Faculty, UUID> {

    Optional<Faculty> findByUserUsername(String username);
}
