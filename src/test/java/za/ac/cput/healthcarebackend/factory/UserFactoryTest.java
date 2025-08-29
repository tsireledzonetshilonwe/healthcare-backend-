package za.ac.cput.healthcarebackend.factory;

import org.junit.jupiter.api.Test;
import za.ac.cput.healthcarebackend.entity.User;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class UserFactoryTest {
    @Test
    void testCreateUser() {
        LocalDate dob = LocalDate.of(2000, 1, 1);
        User user = UserFactory.createUser(1L, "Test User", "test@example.com", "hashedpassword", "1234567890", dob);
        assertNotNull(user);
        assertEquals(1L, user.getId());
        assertEquals("Test User", user.getName());
        assertEquals("test@example.com", user.getEmail());
        assertEquals("hashedpassword", user.getPassword());
        assertEquals("1234567890", user.getPhone());
        assertEquals(dob, user.getDob());
    }
}

