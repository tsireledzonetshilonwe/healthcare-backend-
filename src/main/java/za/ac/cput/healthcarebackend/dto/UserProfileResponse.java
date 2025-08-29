package za.ac.cput.healthcarebackend.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class UserProfileResponse {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private LocalDate dob;
}

