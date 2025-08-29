package za.ac.cput.healthcarebackend.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import za.ac.cput.healthcarebackend.entity.Prescription;
import za.ac.cput.healthcarebackend.entity.User;
import za.ac.cput.healthcarebackend.repository.PrescriptionRepository;
import za.ac.cput.healthcarebackend.repository.UserRepository;
import za.ac.cput.healthcarebackend.service.impl.PrescriptionServiceImpl;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class PrescriptionServiceTest {
    @Mock
    private PrescriptionRepository prescriptionRepository;
    @Mock
    private UserRepository userRepository;
    @InjectMocks
    private PrescriptionServiceImpl prescriptionService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        prescriptionService = new PrescriptionServiceImpl(prescriptionRepository, userRepository);
    }

    @Test
    void testGetPrescriptionsForUser() {
        User user = User.builder().id(1L).build();
        Prescription prescription = Prescription.builder().id(1L).user(user).build();
        when(prescriptionRepository.findByUserId(1L)).thenReturn(Collections.singletonList(prescription));
        List<Prescription> result = prescriptionService.getPrescriptionsForUser(1L);
        assertEquals(1, result.size());
        assertEquals(1L, result.get(0).getId());
    }

    @Test
    void testAddPrescription() {
        Prescription prescription = Prescription.builder().id(1L).build();
        when(prescriptionRepository.save(any(Prescription.class))).thenReturn(prescription);
        Prescription saved = prescriptionService.addPrescription(1L, prescription);
        assertNotNull(saved);
        assertEquals(1L, saved.getId());
    }
}
