package za.ac.cput.healthcarebackend.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import za.ac.cput.healthcarebackend.dto.LoginRequest;
import za.ac.cput.healthcarebackend.dto.SignupRequest;
import za.ac.cput.healthcarebackend.entity.User;
import za.ac.cput.healthcarebackend.service.UserService;

import java.time.LocalDate;
import java.util.Optional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import org.springframework.security.test.context.support.WithMockUser;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class AuthControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private UserService userService;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @WithMockUser
    void signupShouldReturnOk() throws Exception {
        SignupRequest req = new SignupRequest();
        req.setName("Test User");
        req.setEmail("test@example.com");
        req.setPassword("password");
        req.setPhone("1234567890");
        req.setDob(LocalDate.of(2000, 1, 1));
        Mockito.when(userService.register(any(User.class), eq("password"))).thenReturn(new User());
        mockMvc.perform(post("/api/signup")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser
    void loginShouldReturnUnauthorizedForInvalidCredentials() throws Exception {
        LoginRequest req = new LoginRequest();
        req.setEmail("notfound@example.com");
        req.setPassword("wrong");
        Mockito.when(userService.findByEmail("notfound@example.com")).thenReturn(Optional.empty());
        mockMvc.perform(post("/api/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isUnauthorized());
    }
}
