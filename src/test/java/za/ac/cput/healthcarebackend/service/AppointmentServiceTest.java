package za.ac.cput.healthcarebackend.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import za.ac.cput.healthcarebackend.entity.Appointment;
import za.ac.cput.healthcarebackend.entity.User;
import za.ac.cput.healthcarebackend.repository.AppointmentRepository;
import za.ac.cput.healthcarebackend.repository.UserRepository;
import za.ac.cput.healthcarebackend.service.impl.AppointmentServiceImpl;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class AppointmentServiceTest {
    @Mock
    private AppointmentRepository appointmentRepository;
    @Mock
    private UserRepository userRepository;
    @InjectMocks
    private AppointmentServiceImpl appointmentService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        appointmentService = new AppointmentServiceImpl(appointmentRepository, userRepository);
    }

    @Test
    void testGetAppointmentsForUser() {
        User user = User.builder().id(1L).build();
        Appointment appointment = Appointment.builder().id(1L).user(user).build();
        when(appointmentRepository.findByUserId(1L)).thenReturn(Collections.singletonList(appointment));
        List<Appointment> result = appointmentService.getAppointmentsForUser(1L);
        assertEquals(1, result.size());
        assertEquals(1L, result.get(0).getId());
    }

    @Test
    void testAddAppointment() {
        Appointment appointment = Appointment.builder().id(1L).build();
        User user = User.builder().id(1L).build();
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(appointmentRepository.save(any(Appointment.class))).thenReturn(appointment);
        Appointment saved = appointmentService.addAppointment(1L, appointment);
        assertNotNull(saved);
        assertEquals(1L, saved.getId());
    }
}
