package com.SpringBootApplication.HospitalManagementSystem.repository;

import com.SpringBootApplication.HospitalManagementSystem.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}
