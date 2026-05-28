package com.pabitra.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pabitra.entity.Appointment;

public interface AppointmentRepository  extends JpaRepository<Appointment, Long>{

	List<Appointment> findByDoctorName(String doctorName);

	List<Appointment> findByPatientName(String patientName);

	List<Appointment> findByDate(String date);
	
	List<Appointment> findByDoctorNameAndDate(String doctorName, String date);

}
