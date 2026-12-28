
package com.hospital.api.controller;

import com.hospital.api.model.Appointment;
import com.hospital.api.service.AppointmentService;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService service;

    public AppointmentController(AppointmentService service) {
        this.service = service;
    }

    // GET all appointments
    @GetMapping
    public List<Appointment> getAllAppointments(
            @RequestParam(required = false) Integer patientId) {

        if (patientId != null) {
            return service.getByPatientId(patientId);
        }

        return service.getAllAppointments();
    }

    // GET appointment by ID
    @GetMapping("/{id}")
    public ResponseEntity<Appointment> getById(
            @PathVariable int id) {

        return service.getAppointmentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST appointment
    @PostMapping
    public ResponseEntity<Appointment> addAppointment(
            @Valid @RequestBody Appointment appointment) {

        return ResponseEntity.status(201)
                .body(service.addAppointment(appointment));
    }

    // PUT appointment
    @PutMapping("/{id}")
    public Appointment updateAppointment(
            @PathVariable int id,
            @Valid @RequestBody Appointment appointment) {

        return service.updateAppointment(id, appointment);
    }

    // DELETE appointment
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAppointment(
            @PathVariable int id) {

        return service.deleteAppointment(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
