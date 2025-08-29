package za.ac.cput.healthcarebackend.factory;

import za.ac.cput.healthcarebackend.entity.User;
import java.time.LocalDate;

public class UserFactory {
    public static User createUser(Long id, String name, String email, String password, String phone, LocalDate dob) {
        return User.builder()
                .id(id)
                .name(name)
                .email(email)
                .password(password)
                .phone(phone)
                .dob(dob)
                .build();
    }
}

