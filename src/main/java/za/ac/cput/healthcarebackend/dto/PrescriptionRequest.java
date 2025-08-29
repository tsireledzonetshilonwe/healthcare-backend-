package za.ac.cput.healthcarebackend.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class PrescriptionRequest {
    private String doctor;
    private String medication;
    private String dosage;
    private LocalDate start;
    private LocalDate end;
    private String status;
    private String notes;
}

