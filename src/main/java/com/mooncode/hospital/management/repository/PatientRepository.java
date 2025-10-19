package com.mooncode.hospital.management.repository;

import com.mooncode.hospital.management.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    Optional<Patient> findByName(String name);
    List<Patient> findByNameContaining(String name);
}
