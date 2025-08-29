package za.ac.cput.healthcarebackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import za.ac.cput.healthcarebackend.entity.Prescription;
import java.util.List;

public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {
    List<Prescription> findByUserId(Long userId);
}

