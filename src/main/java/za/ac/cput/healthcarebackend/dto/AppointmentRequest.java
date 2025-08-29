package za.ac.cput.healthcarebackend.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class AppointmentRequest {
    private String doctor;
    private String department;
    private LocalDateTime date;
    private String status;
}

