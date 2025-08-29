package za.ac.cput.healthcarebackend.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import za.ac.cput.healthcarebackend.entity.Prescription;
import za.ac.cput.healthcarebackend.entity.User;
import za.ac.cput.healthcarebackend.repository.PrescriptionRepository;
import za.ac.cput.healthcarebackend.repository.UserRepository;
import za.ac.cput.healthcarebackend.service.PrescriptionService;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class PrescriptionServiceImpl implements PrescriptionService {
    private final PrescriptionRepository prescriptionRepository;
    private final UserRepository userRepository;

    @Override
    public List<Prescription> getPrescriptionsForUser(Long userId) {
        return prescriptionRepository.findByUserId(userId);
    }

    @Override
    public Prescription addPrescription(Long userId, Prescription prescription) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        prescription.setUser(user);
        return prescriptionRepository.save(prescription);
    }

    @Override
    public Optional<Prescription> getPrescriptionById(Long id) {
        return prescriptionRepository.findById(id);
    }

    @Override
    public Prescription updatePrescription(Long userId, Long prescriptionId, Prescription updatedPrescription) {
        Prescription prescription = prescriptionRepository.findById(prescriptionId)
                .orElseThrow(() -> new IllegalArgumentException("Prescription not found"));
        if (!prescription.getUser().getId().equals(userId)) {
            throw new SecurityException("Unauthorized");
        }
        prescription.setDoctor(updatedPrescription.getDoctor());
        prescription.setMedication(updatedPrescription.getMedication());
        prescription.setDosage(updatedPrescription.getDosage());
        prescription.setStart(updatedPrescription.getStart());
        prescription.setEnd(updatedPrescription.getEnd());
        prescription.setStatus(updatedPrescription.getStatus());
        prescription.setNotes(updatedPrescription.getNotes());
        return prescriptionRepository.save(prescription);
    }

    @Override
    public void deletePrescription(Long userId, Long prescriptionId) {
        Prescription prescription = prescriptionRepository.findById(prescriptionId)
                .orElseThrow(() -> new IllegalArgumentException("Prescription not found"));
        if (!prescription.getUser().getId().equals(userId)) {
            throw new SecurityException("Unauthorized");
        }
        prescriptionRepository.delete(prescription);
    }
}

