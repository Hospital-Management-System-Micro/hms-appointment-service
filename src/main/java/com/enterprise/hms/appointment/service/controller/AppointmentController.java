package com.enterprise.hms.appointment.service.controller;

import com.enterprise.hms.appointment.service.dto.AppointmentDto;
import com.enterprise.hms.appointment.service.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService service;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'SYSTEM')")
    public ResponseEntity<Void> create(@Valid @RequestBody AppointmentDto request) {
        // Logic implemented here
        return ResponseEntity.ok().build();
    }

    @GetMapping
    @PreAuthorize("hasAnyAuthority('SCOPE_read')")
    public ResponseEntity<Void> getAll() {
        return ResponseEntity.ok().build();
    }
}
