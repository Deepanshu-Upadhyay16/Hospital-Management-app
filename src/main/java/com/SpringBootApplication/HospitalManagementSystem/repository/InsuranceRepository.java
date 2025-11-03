package com.SpringBootApplication.HospitalManagementSystem.repository;

import com.SpringBootApplication.HospitalManagementSystem.entity.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
}
