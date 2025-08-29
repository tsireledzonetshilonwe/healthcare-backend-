package za.ac.cput.healthcarebackend.service;

import za.ac.cput.healthcarebackend.entity.User;
import java.util.Optional;

public interface UserService {
    User register(User user, String rawPassword);
    Optional<User> findByEmail(String email);
    Optional<User> findById(Long id);
    User updateProfile(Long userId, User updatedUser);
    boolean checkPassword(User user, String rawPassword);
}

