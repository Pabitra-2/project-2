package com.pabitra.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.pabitra.entity.Doctor;
import com.pabitra.service.DoctorService;

@Controller
@RequestMapping("/admin")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    // LIST
    @GetMapping("/doctors")
    public String listDoctors(Model model) {
        model.addAttribute("doctors", doctorService.getAllDoctors());
        return "doctors";
    }


    // ADD PAGE
    @GetMapping("/add-doctor")
    public String addDoctorForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        return "addDoctor";
    }

    // SAVE
    @PostMapping("/save-doctor")
    public String saveDoctor(@ModelAttribute Doctor doctor) {
        doctorService.saveDoctor(doctor);
        return "redirect:/admin/doctors";
    }

    // DELETE
    @GetMapping("/delete-doctor/{id}")
    public String deleteDoctor(@PathVariable Long id) {
        doctorService.deleteDoctor(id);
        return "redirect:/admin/doctors";
    }

    // EDIT PAGE
//    @GetMapping("/edit-doctor/{id}")
//    public String editDoctor(@PathVariable Long id, Model model) {
//        model.addAttribute("doctor", doctorService.getDoctorById(id));
//        return "editDoctor";
//    }
    @GetMapping("/edit-doctor/{id}")
    public String editDoctor(@PathVariable Long id, Model model) {

        Doctor doctor = doctorService.getDoctorById(id);

        if (doctor == null) {
            return "redirect:/admin/doctors"; // ✅ prevents error
        }

        model.addAttribute("doctor", doctor);
        return "editDoctor";
    }

    // UPDATE
    @PostMapping("/update-doctor")
    public String updateDoctor(@ModelAttribute Doctor doctor) {
        doctorService.saveDoctor(doctor);
        return "redirect:/admin/doctors";
    }
}