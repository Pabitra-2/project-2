package com.pabitra.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.pabitra.entity.Appointment;
import com.pabitra.entity.Patient;
import com.pabitra.repository.AppointmentRepository;
import com.pabitra.repository.PatientRepository;
import com.pabitra.service.AppointmentService;
import com.pabitra.service.DoctorService;
import com.pabitra.service.PatientService;

@Controller
@RequestMapping("/patient")
public class PatientController {

    @Autowired
    private PatientRepository repo;

    @Autowired
    private AppointmentRepository appointmentRepo;

    @Autowired
    private PatientService patientService;

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private DoctorService doctorService;

    // ✅ LIST PATIENTS (Pagination + Search)
    @GetMapping("/list")
    public String getPatients(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(required = false) String keyword,
            Model model) {

        Page<Patient> patientPage;

        if (keyword != null && !keyword.isEmpty()) {
            List<Patient> list = repo.findByNameContainingIgnoreCase(keyword);
            patientPage = new PageImpl<>(list);
        } else {
            patientPage = repo.findAll(PageRequest.of(page, size));
        }

        model.addAttribute("patients", patientPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", patientPage.getTotalPages());
        model.addAttribute("keyword", keyword);

        return "patients";
    }

    // ✅ ADD PATIENT PAGE
    @GetMapping("/add")
    public String addPatientForm(Model model) {
        model.addAttribute("patient", new Patient());
        return "addPatient";
    }

    // ✅ SAVE PATIENT
    @PostMapping("/save")
    public String savePatient(@ModelAttribute Patient patient) {
        patientService.savePatient(patient);
        return "redirect:/patient/list";
    }

    // ✅ DELETE PATIENT
    @GetMapping("/delete/{id}")
    public String deletePatient(@PathVariable Long id) {
        patientService.deletePatient(id);
        return "redirect:/patient/list";
    }

    // ✅ EDIT PATIENT PAGE (FIXED)
    @GetMapping("/edit/{id}")
    public String editPatient(@PathVariable Long id, Model model) {
        model.addAttribute("patient", patientService.findById(id));
        return "editPatient";
    }

    // ✅ UPDATE PATIENT
    @PostMapping("/update")
    public String updatePatient(@ModelAttribute Patient patient) {
        patientService.savePatient(patient);
        return "redirect:/patient/list";
    }

    // ================== APPOINTMENT ==================

    // ✅ BOOK APPOINTMENT PAGE
    @GetMapping("/book")
    public String bookForm(Model model) {
        model.addAttribute("appointment", new Appointment());
        model.addAttribute("doctors", doctorService.getAllDoctors());
        return "bookAppointment";
    }

    // ✅ SAVE APPOINTMENT (ERROR HANDLING ADDED)
    @PostMapping("/book")
    public String saveAppointment(@ModelAttribute Appointment appointment,
                                 Model model) {
        try {
            appointmentService.bookAppointment(appointment);
            return "redirect:/patient/appointments";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("doctors", doctorService.getAllDoctors());
            return "bookAppointment";
        }
    }

    // ✅ VIEW APPOINTMENTS + FILTER + EDIT
    @GetMapping("/appointments")
    public String appointments(
            @RequestParam(required = false) String date,
            @RequestParam(required = false) Long id,
            Model model) {

        List<Appointment> list;

        if (date != null && !date.isEmpty()) {
            list = appointmentRepo.findByDate(date);
        } else {
            list = appointmentRepo.findAll();
        }

        model.addAttribute("appointments", list);
        model.addAttribute("date", date);

        // ✅ EDIT APPOINTMENT
        if (id != null) {
            model.addAttribute("appointment",
                    appointmentService.getAppointmentById(id));
            model.addAttribute("doctors",
                    doctorService.getAllDoctors());
        }

        return "appointments";
    }

    // ✅ UPDATE APPOINTMENT
    @PostMapping("/update-appointment")
    public String updateAppointment(@ModelAttribute Appointment appointment) {
        appointmentService.bookAppointment(appointment);
        return "redirect:/patient/appointments";
    }
   
}