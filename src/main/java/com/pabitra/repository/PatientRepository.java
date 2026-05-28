package com.pabitra.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.pabitra.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long> { // ✅ FIXED

    List<Patient> findByNameContainingIgnoreCase(String name);
}