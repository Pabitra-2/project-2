//package com.pabitra.service;
//
//import java.util.List;
//
//import org.jspecify.annotations.Nullable;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.pabitra.entity.Appointment;
//import com.pabitra.repository.AppointmentRepository;
//
//@Service
//public class AppointmentService {
//
//    @Autowired
//    private AppointmentRepository repo;
//
//    // ✅ Book Appointment
//    public void bookAppointment(Appointment appointment) {
//        repo.save(appointment);
//    }
//
//    // ✅ Get All Appointments
//    public List<Appointment> getAllAppointments() {
//        return repo.findAll();
//    }
//
//    // ✅ Get Appointment By ID
//    public Appointment getAppointmentById(Long id) {
//        return repo.findById(id).orElse(null);
//    }
//
//    // ✅ Update Appointment
//    public void updateAppointment(Appointment appointment) {
//        repo.save(appointment);
//    }
//
//    // ✅ Cancel/Delete Appointment
//    public void cancelAppointment(Long id) {
//        repo.deleteById(id);
//    }
//
//    // ✅ Get Appointments by Doctor
//    public List<Appointment> getByDoctorName(String doctorName) {
//        return repo.findByDoctorName(doctorName);
//    }
//
//    // ✅ Get Appointments by Patient
//    public List<Appointment> getByPatientName(String patientName) {
//        return repo.findByPatientName(patientName);
//    }
//
//	public @Nullable Object getById(Integer id) {
//		// TODO Auto-generated method stub
//		return null;
//	}
//}
package com.pabitra.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pabitra.entity.Appointment;
import com.pabitra.repository.AppointmentRepository;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository repo;

    // All slots
    private List<String> slots = Arrays.asList(
            "10AM","11AM","12PM","1PM","2PM","3PM","4PM"
    );

    // ✅ BOOK APPOINTMENT (SMART)
    public void bookAppointment(Appointment appointment) {

        List<Appointment> booked =
                repo.findByDoctorNameAndDate(
                        appointment.getDoctorName(),
                        appointment.getDate()
                );

        // ❌ Prevent duplicate slot booking
        for (Appointment a : booked) {
            if (a.getTimeSlot().equals(appointment.getTimeSlot())) {
                throw new RuntimeException("Slot already booked!");
            }
        }

        appointment.setStatus("BOOKED");
        repo.save(appointment);
    }

    // ✅ Get available slots
    public List<String> getAvailableSlots(String doctor, String date) {

        List<Appointment> booked =
                repo.findByDoctorNameAndDate(doctor, date);

        List<String> available = new java.util.ArrayList<>(slots);

        for (Appointment a : booked) {
            available.remove(a.getTimeSlot());
        }

        return available;
    }

    public List<Appointment> getAllAppointments() {
        return repo.findAll();
    }

    public Appointment getAppointmentById(Long id) {
        return repo.findById(id).orElse(null);
    }
}