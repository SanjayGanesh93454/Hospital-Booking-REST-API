
package com.hospital.api.service;

import com.hospital.api.model.Appointment;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AppointmentService {

    private final Map<Integer, Appointment> appointments =
            new ConcurrentHashMap<>();

    public Appointment addAppointment(Appointment appointment) {

        if (appointments.putIfAbsent(
                appointment.getAppointmentId(), appointment) != null) {
            throw new IllegalArgumentException(
                    "Appointment already exists");
        }

        return appointment;
    }

    public List<Appointment> getAllAppointments() {
        return appointments.values()
                .stream()
                .sorted(Comparator.comparingInt(
                        Appointment::getAppointmentId))
                .toList();
    }

    public Optional<Appointment> getAppointmentById(int id) {
        return Optional.ofNullable(appointments.get(id));
    }

    public Appointment updateAppointment(
            int id, Appointment updatedAppointment) {

        if (!appointments.containsKey(id)) {
            throw new NoSuchElementException(
                    "Appointment not found");
        }

        updatedAppointment.setAppointmentId(id);
        appointments.put(id, updatedAppointment);

        return updatedAppointment;
    }

    public boolean deleteAppointment(int id) {
        return appointments.remove(id) != null;
    }

    public List<Appointment> getByPatientId(int patientId) {
        return appointments.values()
                .stream()
                .filter(a -> a.getPatientId() == patientId)
                .sorted(Comparator.comparing(
                        Appointment::getAppointmentTime))
                .toList();
    }
}
