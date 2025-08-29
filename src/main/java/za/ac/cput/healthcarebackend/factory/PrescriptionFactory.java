package za.ac.cput.healthcarebackend.factory;

import za.ac.cput.healthcarebackend.entity.Prescription;
import za.ac.cput.healthcarebackend.entity.User;
import java.time.LocalDate;

public class PrescriptionFactory {
    public static Prescription createPrescription(Long id, User user, String doctor, String medication, String dosage, LocalDate start, LocalDate end, String status, String notes) {
        return Prescription.builder()
                .id(id)
                .user(user)
                .doctor(doctor)
                .medication(medication)
                .dosage(dosage)
                .start(start)
                .end(end)
                .status(status)
                .notes(notes)
                .build();
    }
}

