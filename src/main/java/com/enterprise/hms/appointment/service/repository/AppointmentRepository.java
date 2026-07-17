package com.enterprise.hms.appointment.service.repository;

import com.enterprise.hms.appointment.service.domain.entity.Appointment;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, UUID> {
    
    // Performance optimized custom query example
    @Query("SELECT e FROM Appointment e WHERE e.status = :status")
    List<Appointment> findByStatus(@Param("status") String status);
}
