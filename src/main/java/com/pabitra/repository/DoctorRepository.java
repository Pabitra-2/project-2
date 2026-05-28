package com.pabitra.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pabitra.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long>{

	List<Doctor> findBySpecialization(String specialization);

}
