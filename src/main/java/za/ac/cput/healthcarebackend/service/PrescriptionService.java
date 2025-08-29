package za.ac.cput.healthcarebackend.service;

import za.ac.cput.healthcarebackend.entity.Prescription;
import java.util.List;
import java.util.Optional;

public interface PrescriptionService {
    List<Prescription> getPrescriptionsForUser(Long userId);
    Prescription addPrescription(Long userId, Prescription prescription);
    Optional<Prescription> getPrescriptionById(Long id);
    Prescription updatePrescription(Long userId, Long prescriptionId, Prescription updatedPrescription);
    void deletePrescription(Long userId, Long prescriptionId);
}

