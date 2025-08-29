package za.ac.cput.healthcarebackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import za.ac.cput.healthcarebackend.entity.Appointment;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByUserId(Long userId);
}

