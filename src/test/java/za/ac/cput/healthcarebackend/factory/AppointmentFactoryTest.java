package za.ac.cput.healthcarebackend.factory;

import org.junit.jupiter.api.Test;
import za.ac.cput.healthcarebackend.entity.Appointment;
import za.ac.cput.healthcarebackend.entity.User;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class AppointmentFactoryTest {
    @Test
    void testCreateAppointment() {
        User user = User.builder().id(1L).name("Test User").email("test@example.com").build();
        LocalDateTime date = LocalDateTime.of(2025, 8, 29, 10, 0);
        Appointment appointment = AppointmentFactory.createAppointment(1L, user, "Dr. Smith", "Cardiology", date, "Scheduled");
        assertNotNull(appointment);
        assertEquals(1L, appointment.getId());
        assertEquals(user, appointment.getUser());
        assertEquals("Dr. Smith", appointment.getDoctor());
        assertEquals("Cardiology", appointment.getDepartment());
        assertEquals(date, appointment.getDate());
        assertEquals("Scheduled", appointment.getStatus());
    }
}

