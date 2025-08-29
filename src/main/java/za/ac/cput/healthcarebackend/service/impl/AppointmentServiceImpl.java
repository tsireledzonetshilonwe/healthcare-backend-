package za.ac.cput.healthcarebackend.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import za.ac.cput.healthcarebackend.entity.Appointment;
import za.ac.cput.healthcarebackend.entity.User;
import za.ac.cput.healthcarebackend.repository.AppointmentRepository;
import za.ac.cput.healthcarebackend.repository.UserRepository;
import za.ac.cput.healthcarebackend.service.AppointmentService;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class AppointmentServiceImpl implements AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final UserRepository userRepository;

    @Override
    public List<Appointment> getAppointmentsForUser(Long userId) {
        return appointmentRepository.findByUserId(userId);
    }

    @Override
    public Appointment addAppointment(Long userId, Appointment appointment) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        appointment.setUser(user);
        return appointmentRepository.save(appointment);
    }

    @Override
    public Optional<Appointment> getAppointmentById(Long id) {
        return appointmentRepository.findById(id);
    }

    @Override
    public Appointment updateAppointment(Long userId, Long appointmentId, Appointment updatedAppointment) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new IllegalArgumentException("Appointment not found"));
        if (!appointment.getUser().getId().equals(userId)) {
            throw new SecurityException("Unauthorized");
        }
        appointment.setDoctor(updatedAppointment.getDoctor());
        appointment.setDepartment(updatedAppointment.getDepartment());
        appointment.setDate(updatedAppointment.getDate());
        appointment.setStatus(updatedAppointment.getStatus());
        return appointmentRepository.save(appointment);
    }

    @Override
    public void deleteAppointment(Long userId, Long appointmentId) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new IllegalArgumentException("Appointment not found"));
        if (!appointment.getUser().getId().equals(userId)) {
            throw new SecurityException("Unauthorized");
        }
        appointmentRepository.delete(appointment);
    }
}

