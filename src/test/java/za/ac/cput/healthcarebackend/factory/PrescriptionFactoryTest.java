package za.ac.cput.healthcarebackend.factory;

import org.junit.jupiter.api.Test;
import za.ac.cput.healthcarebackend.entity.Prescription;
import za.ac.cput.healthcarebackend.entity.User;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class PrescriptionFactoryTest {
    @Test
    void testCreatePrescription() {
        User user = User.builder().id(1L).name("Test User").email("test@example.com").build();
        LocalDate start = LocalDate.of(2025, 8, 29);
        LocalDate end = LocalDate.of(2025, 9, 5);
        Prescription prescription = PrescriptionFactory.createPrescription(
                1L,
                user,
                "Dr. Smith",
                "MedX",
                "2x daily",
                start,
                end,
                "Active",
                "Take with food"
        );
        assertNotNull(prescription);
        assertEquals(1L, prescription.getId());
        assertEquals(user, prescription.getUser());
        assertEquals("Dr. Smith", prescription.getDoctor());
        assertEquals("MedX", prescription.getMedication());
        assertEquals("2x daily", prescription.getDosage());
        assertEquals(start, prescription.getStart());
        assertEquals(end, prescription.getEnd());
        assertEquals("Active", prescription.getStatus());
        assertEquals("Take with food", prescription.getNotes());
    }
}

