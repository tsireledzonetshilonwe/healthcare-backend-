package za.ac.cput.healthcarebackend.service;

import za.ac.cput.healthcarebackend.entity.Appointment;
import java.util.List;
import java.util.Optional;

public interface AppointmentService {
    List<Appointment> getAppointmentsForUser(Long userId);
    Appointment addAppointment(Long userId, Appointment appointment);
    Optional<Appointment> getAppointmentById(Long id);
    Appointment updateAppointment(Long userId, Long appointmentId, Appointment updatedAppointment);
    void deleteAppointment(Long userId, Long appointmentId);
}

