package za.ac.cput.healthcarebackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import za.ac.cput.healthcarebackend.entity.User;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}

