
package com.hospital.api.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hospital.api.model.Appointment;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class AppointmentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testCreateAppointment() throws Exception {

        Appointment appointment = new Appointment(
                1, 101, 201,
                "Sanjay", "Dr. Kumar",
                LocalDateTime.now().plusDays(2)
        );

        mockMvc.perform(post("/api/appointments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(appointment)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.appointmentId").value(1));
    }

    @Test
    void testGetAllAppointments() throws Exception {

        mockMvc.perform(get("/api/appointments"))
                .andExpect(status().isOk());
    }

    @Test
    void testGetAppointmentByIdNotFound() throws Exception {

        mockMvc.perform(get("/api/appointments/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testInvalidAppointment() throws Exception {

        Appointment appointment = new Appointment(
                -1, 101, 201,
                "", "Dr. Kumar",
                LocalDateTime.now().minusDays(1)
        );

        mockMvc.perform(post("/api/appointments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(appointment)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testDeleteAppointmentNotFound() throws Exception {

        mockMvc.perform(delete("/api/appointments/999"))
                .andExpect(status().isNotFound());
    }
}
