package com.SpringBootApplication.HospitalManagementSystem.repository;

import com.SpringBootApplication.HospitalManagementSystem.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}
