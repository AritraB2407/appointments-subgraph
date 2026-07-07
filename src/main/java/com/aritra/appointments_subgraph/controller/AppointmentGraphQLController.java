package com.aritra.appointments_subgraph.controller;

import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Map;

@Controller
public class AppointmentGraphQLController {

    // Hardcoded data — no DB needed for learning Federation
    private static final List<Map<String, Object>> APPOINTMENTS = List.of(
        Map.of("id", "1", "doctorId", "1", "patientName", "Ramesh Kumar", 
               "date", "2026-07-10", "status", "CONFIRMED"),
        Map.of("id", "2", "doctorId", "1", "patientName", "Sunita Devi", 
               "date", "2026-07-11", "status", "PENDING"),
        Map.of("id", "3", "doctorId", "2", "patientName", "Arjun Singh", 
               "date", "2026-07-12", "status", "CONFIRMED"),
        Map.of("id", "4", "doctorId", "3", "patientName", "Meera Pillai", 
               "date", "2026-07-13", "status", "CANCELLED")
    );

    @QueryMapping
    public List<Map<String, Object>> allAppointments() {
        return APPOINTMENTS;
    }

    @SchemaMapping(typeName = "Doctor", field = "appointments")
    public List<Map<String, Object>> appointments(Map<String, Object> doctor) {
        String doctorId = doctor.get("id").toString();
        return APPOINTMENTS.stream()
                .filter(apt -> apt.get("doctorId").equals(doctorId))
                .toList();
    }
}