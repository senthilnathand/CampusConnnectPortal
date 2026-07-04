package com.campusconnect.infrastructure.persistence.entity;

import com.campusconnect.shared.audit.AuditableEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "students")
@Getter
@Setter
public class Student extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(unique = true)
    private String admissionNumber;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    @Column
    private Integer semester;

    @Column(precision = 4, scale = 2)
    private java.math.BigDecimal cgpa;

    @Column(nullable = false)
    private boolean deleted = false;

    @Version
    private Long version;
}
