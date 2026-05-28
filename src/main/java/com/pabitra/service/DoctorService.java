package com.pabitra.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pabitra.entity.Doctor;
import com.pabitra.repository.DoctorRepository;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository repo;

    // SAVE
    public void saveDoctor(Doctor doctor) {
        repo.save(doctor);
    }

    // GET ALL
    public List<Doctor> getAllDoctors() {
        return repo.findAll();
    }

    // DELETE
    public void deleteDoctor(Long id) {
        repo.deleteById(id);
    }

    // GET BY ID (IMPORTANT for edit)
    public Doctor getDoctorById(Long id) {
        return repo.findById(id).orElse(null);
    }
}