package com.enterprise.hms.appointment.service.service;

import com.enterprise.hms.appointment.service.domain.entity.Appointment;
import com.enterprise.hms.appointment.service.repository.AppointmentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class AppointmentService {

    private final AppointmentRepository repository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Transactional
    public Appointment create(Appointment entity) {
        log.info("Creating new {}", "Appointment");
        Appointment saved = repository.save(entity);
        
        // Publish state-change event to Kafka (Eventual Consistency / Outbox pattern approach)
        kafkaTemplate.send("appointment-events", saved.getId().toString(), saved);
        return saved;
    }

    @Transactional(readOnly = true)
    public List<Appointment> getAllActive() {
        return repository.findByStatus("ACTIVE");
    }
}
