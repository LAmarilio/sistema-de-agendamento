package com.leonardo.agenda_api.repository;

import com.leonardo.agenda_api.entity.Appointment;
import com.leonardo.agenda_api.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, UUID> {
    List<Appointment> findAppointmentsByUser(User user);
}
