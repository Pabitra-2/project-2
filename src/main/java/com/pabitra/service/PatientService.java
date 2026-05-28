package com.pabitra.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pabitra.entity.Patient;
import com.pabitra.repository.PatientRepository;

@Service
public class PatientService {

    @Autowired
    private PatientRepository repo;

    // SAVE / UPDATE PATIENT
    public Patient savePatient(Patient patient) {
        return repo.save(patient);
    }

    // GET ALL PATIENTS
    public List<Patient> getAllPatients() {
        return repo.findAll();
    }

    // GET PATIENT BY ID
    public Optional<Patient> findById(Long id) {
        return repo.findById(id);
    }

    // DELETE PATIENT
    public void deletePatient(Long id) {
        repo.deleteById(id);
    }
}