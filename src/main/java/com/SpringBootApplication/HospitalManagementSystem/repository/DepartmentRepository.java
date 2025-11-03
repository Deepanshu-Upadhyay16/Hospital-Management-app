package com.SpringBootApplication.HospitalManagementSystem.repository;

import com.SpringBootApplication.HospitalManagementSystem.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
