package za.ac.cput.healthcarebackend.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class SignupRequest {
    private String name;
    private String email;
    private String password;
    private String phone;
    private LocalDate dob;
}

