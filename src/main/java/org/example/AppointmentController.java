package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentRepository repository;

    // CREATE
    @PostMapping
    public Appointment createAppointment(@RequestBody Appointment appointment) {
        return repository.save(appointment);
    }

    // READ ALL
    @GetMapping
    public List<Appointment> getAllAppointments() {
        return repository.findAll();
    }

    // READ ONE
    @GetMapping("/{id}")
    public Appointment getAppointmentById(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Appointment updateAppointment(@PathVariable Long id, @RequestBody Appointment updated) {
        Optional<Appointment> optional = repository.findById(id);
        if (optional.isPresent()) {
            Appointment appointment = optional.get();
            appointment.setPatientName(updated.getPatientName());
            appointment.setDoctorName(updated.getDoctorName());
            appointment.setAppointmentDate(updated.getAppointmentDate());
            appointment.setStatus(updated.getStatus());
            return repository.save(appointment);
        }
        return null;
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteAppointment(@PathVariable Long id) {
        repository.deleteById(id);
        return "Appointment deleted with id: " + id;
    }
}